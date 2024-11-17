package agh.ics.oop.model;

import java.util.*;
import java.util.List;
public class GrassField extends AbstractWorldMap implements WorldMap {

    private final Map<Vector2d, Grass> grasses = new HashMap<>();
    private final double mapBoundary;
    private Vector2d righttopBoundgrass = new Vector2d(0, 0);
    private Vector2d leftdownBoundgrass = new Vector2d(65536, 65535);
    private Vector2d righttopBoundanimals = new Vector2d(0, 0);
    private Vector2d leftdownBoundanimals = new Vector2d(65536, 65535);

    public GrassField(int grassCount) {
        this.mapBoundary = Math.sqrt(grassCount * 10);
        generateGrassFields(grassCount);
    }


    private void generateGrassFields(int count) {
        RandomPositionGenerator randomPositionGenerator = new RandomPositionGenerator((int) mapBoundary + 1, (int) mapBoundary + 1, count);

        for (Vector2d position : randomPositionGenerator) {
            grasses.put(position, new Grass(position));
            righttopBoundgrass = righttopBoundgrass.upperRight(position);
            leftdownBoundgrass = leftdownBoundgrass.lowerLeft(position);
        }
    }


    @Override
    public boolean isOccupied(Vector2d position) {
        return animals.containsKey(position) || grasses.containsKey(position);
    }

    @Override
    public WorldElement objectAt(Vector2d position) {
        if (animals.containsKey(position)) {
            return animals.get(position);
        } else {
            return grasses.get(position);
        }
    }

    public void findMinMaxAnimal() {

        for (Vector2d key : animals.keySet()) {
            leftdownBoundanimals = key.lowerLeft(leftdownBoundanimals);
            righttopBoundanimals = key.upperRight(righttopBoundanimals);
        }

    }

    @Override
    protected Vector2d findLowerLeftBound() {
        findMinMaxAnimal();
        return leftdownBoundanimals.lowerLeft(leftdownBoundgrass);
    }

    @Override
    protected Vector2d findUpperRightBound() {
        findMinMaxAnimal();
        return righttopBoundanimals.upperRight(righttopBoundgrass);
    }

    protected Vector2d getGrassPosition(){
        return grasses.keySet().iterator().next();
    }

    @Override
    public List<WorldElement> getElements(){
        List<WorldElement> elements = super.getElements();
        elements.addAll(grasses.values());
        return elements;
    }
}

