import Vehicle

class Truck(Vehicle.Vehicle):
    def __init__(self, image, color=(0,0,0), width=100, height=75, locx=0, locy=0):
        super().__init__(self, image, color, width, height, locx, locy)

    def move(self):
        self.x += 0.5 * self.speed