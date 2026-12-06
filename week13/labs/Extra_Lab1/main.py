import pygame
import Vehicle
import Ambulance
import GameObject

def main():
    pygame.init()
    canvas = pygame.display.set_mode((1240, 820))
    car1 = Vehicle.Vehicle(canvas, "./Images/orange_truck.png", "d")
    car2 = Ambulance.Ambulance(canvas, "./Images/ambulance.png", locx=0, locy=100)
    car2.scale(2)
    tree = GameObject.GameObject(canvas, "./Images/tree.png", locx=1000)
    listOfVehicles = [car1, car2]
    keepRunning = True
    while (keepRunning):
        canvas.fill((0, 0, 0))
        for car in listOfVehicles:
            car.processOneEvent()
            car.draw()
            car.isCollidingWith(tree)
        tree.draw()
        pygame.display.flip()
        for event in pygame.event.get():
            if (event.type == pygame.QUIT):
                keepRunning = False

if __name__ == "__main__":
    main()