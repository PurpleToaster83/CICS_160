import pygame
from Vehicle import Vehicle
from Truck import Truck
from RaceCar import RaceCar

def main():
    pygame.init()
    canvas      = pygame.display.set_mode((1240, 820))
    car1 = Vehicle("./Images/green_car.png", locy=0)
    truck1 = Truck("./Images/orange_truck.png", locy=100)
    racecar1 = RaceCar("./Images/yellow_convertible.png", locy=200)
    listOfVehicles = [car1, truck1, racecar1]
    tree = Vehicle("./Images/tree.png", locx=1000)
    keepRunning = True
    while (keepRunning):
        for veh in listOfVehicles:
            canvas.blit(veh.getImage(),veh.getPosition())
        canvas.blit(tree.getImage(),tree.getPosition())
        pygame.display.flip()

        for veh in listOfVehicles:
            if veh.isCollidingWith(tree):
                print("the car and the tree have collided!!!")
            pressedKeys =  pygame.key.get_pressed()
            if pressedKeys[pygame.K_d]:
                veh.move()
        for event in pygame.event.get():
            if (event.type == pygame.QUIT):
                keepRunning = False

if __name__ == "__main__":
    main()