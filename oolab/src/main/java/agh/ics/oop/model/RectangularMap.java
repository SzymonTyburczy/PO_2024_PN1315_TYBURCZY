package agh.ics.oop.model;

public class RectangularMap extends AbstractWorldMap implements WorldMap {
    private static final Vector2d LOWER_LEFT = new Vector2d(0, 0);
    private final Vector2d upperRight;

    public RectangularMap(int width, int height) {
        upperRight = new Vector2d(width - 1, height - 1);
    }

    @Override
    public boolean canMoveTo(Vector2d position) {
        return isInMapBounds(position) && !this.isOccupied(position);
    }

    protected boolean isInMapBounds(Vector2d position) {
        return position.follows(LOWER_LEFT) && position.precedes(upperRight);
    }

    @Override
    protected Vector2d findLowerLeftBound() {
        return LOWER_LEFT;
    }

    @Override
    protected Vector2d findUpperRightBound() {
        return upperRight;
    }

}