import Vehicle

class Ambulance(Vehicle.Vehicle):
    def __init__(self, screen, image):
        super().__init__(screen, image)

    def move(self):
        self.x += 2 * self.vel