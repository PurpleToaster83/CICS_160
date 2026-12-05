import pygame
import GameObject

class MoveableEntity(GameObject.GameObject):
    def __init__(self, screen, image, move_key="d", width=100, height=75, locx=0, locy=0, vel=1, fuel=100):
        super().__init__(screen, image, width, height, locx, locy)
        self.move_key = move_key
        self.vel = vel
        self.fuel = fuel

    def getVelocity(self):
        return self.vel

    def getFuel(self):
        return self.fuel

    def setVelocity(self, v):
        self.vel = v

    def setFuel(self, f):
        self.fuel = f

    def setPosition(self, x, y):
        self.x = x
        self.y = y

    def setX(self, x):
        self.x = x

    def setY(self, y):
        self.y = y

    def move(self):
        self.x += self.vel

    def processOneEvent(self):
        pressedKeys = pygame.key.get_pressed()
        if pressedKeys[ord(self.move_key)]:
            self.move()
        for event in pygame.event.get():
            if (event.type == pygame.QUIT):
                return False
        return True