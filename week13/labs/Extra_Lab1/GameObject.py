import pygame

class GameObject(pygame.sprite.Sprite):
    def __init__(self, screen, image, width=100, height=75, locx=0, locy=0):
        self.original_image = pygame.image.load(image)
        self.image = self.original_image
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

    def scale(self, scale_factor):
        self.original_image = pygame.transform.scale(self.original_image, (scale_factor * self.width, scale_factor * self.height))
        self.image = self.original_image
        self.height = pygame.Surface.get_height(self.image)
        self.width = pygame.Surface.get_width(self.image)

    def draw(self):
        self.screen.blit(self.image, (self.x, self.y))