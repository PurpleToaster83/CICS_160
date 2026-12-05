import pygame

class GameObject(pygame.sprite.Sprite):
    def __init__(self, screen, image, width=100, height=75, locx=0, locy=0):
        self.image = pygame.image.load(image)
        self.screen = screen
        self.width = width
        self.height = height
        self.x = locx
        self.y = locy

    def getImage(self):
        return self.image

    def getPosition(self):
        return ((self.x, self.y))

    def getX(self):
        return(self.x)

    def getY(self):
        return(self.y)

    def getWidth(self):
        return(self.width)

    def getHeight(self):
        return(self.height)

    def draw(self):
        self.screen.blit(self.image, (self.x, self.y))