import pygame
import Vehicle
import Ambulance
import GameObject

def main():
    pygame.init()
    canvas = pygame.display.set_mode((1240, 820))
    car1 = Vehicle.Vehicle(canvas, "./Images/orange_truck.png", "d")
    car2 = Ambulance.Ambulance(canvas, "./Images/ambulance.png")
    tree = GameObject.GameObject(canvas, "./Images/tree.png", locx=1000)
    listOfVehicles = [car1, car2]
    keepRunning = True
    while (keepRunning):
        for car in listOfVehicles:
            car.draw()
        tree.draw()
        pygame.display.flip()
        if car1.isCollidingWith(tree):
            print("the car and the tree have collided!!!")
        if(not car1.processOneEvent()):
            keepRunning = False

if __name__ == "__main__":
    main()