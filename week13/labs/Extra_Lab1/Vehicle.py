import MoveableEntity

class Vehicle(MoveableEntity.MoveableEntity):
    def __init__(self, screen, image, move_key="d", width=100, height=75, locx=0, locy=0, vel=1, fuel=100):
        super().__init__(screen, image, move_key, width, height, locx, locy, vel, fuel)

    def isCollidingWith(self,otherEntity):
        if self.getX()+self.getWidth() >= otherEntity.getX() and \
            self.getX() <= otherEntity.getX() + otherEntity.getWidth() and \
            self.getY()  <= otherEntity.getY() + otherEntity.getHeight() and \
            self.getY() + self.getHeight() >= otherEntity.getY():
            return (True)
        else:
            return(False)

