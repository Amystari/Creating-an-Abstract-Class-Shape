                   <<abstract>>
                      Shape
          -------------------------------
          + surface_area() : double
          + volume() : double
          -------------------------------
                     /   |   \
                    /    |    \
                   /     |     \
                  /      |      \

         Sphere        Cylinder        Cone
   ----------------   ----------------   ----------------
   - radius: double   - radius: double   - radius: double
                      - height: double   - height: double
   ----------------   ----------------   ----------------
   + Sphere(radius)   + Cylinder(r,h)    + Cone(r,h)
   + surface_area()   + surface_area()   + surface_area()
   + volume()         + volume()         + volume()
   + toString()       + toString()       + toString()

                 ShapeArray
         --------------------------
         + main(args:String[]) : void
         --------------------------
