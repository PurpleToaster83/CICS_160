import Vehicle

class Ambulance(Vehicle.Vehicle):
    def __init__(self, screen, image, locx=0, locy=0):
        super().__init__(screen, image, locx=locx, locy=locy)

    def move(self):
        self.x += 2 * self.vel