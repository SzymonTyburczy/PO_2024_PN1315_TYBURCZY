package agh.ics.oop.model;

import java.util.Iterator;
import java.util.Random;

public class RandomPositionGenerator implements Iterable<Vector2d> {
    private final int maxWidth;
    private final int maxHeight;
    private final int grassCount;

    public RandomPositionGenerator(int maxWidth, int maxHeight, int grassCount) {
        if (grassCount > maxWidth * maxHeight) {
            throw new IllegalArgumentException("Grass count exceeds available positions on the map.");
        }

        this.maxWidth = maxWidth;
        this.maxHeight = maxHeight;
        this.grassCount = grassCount;
    }

    @Override
    public Iterator<Vector2d> iterator() {
        return new Iterator<>() {
            private final int[] randomOrder = generateRandomOrder();
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < grassCount;
            }

            @Override
            public Vector2d next() {

                int position = randomOrder[currentIndex++];
                int x = position % maxWidth;
                int y = position / maxWidth;
                return new Vector2d(x, y);
            }

            private int[] generateRandomOrder() {
                int totalPositions = maxWidth * maxHeight;
                int[] order = new int[totalPositions];
                for (int i = 0; i < totalPositions; i++) {
                    order[i] = i;
                }

                Random random = new Random();
                for (int i = totalPositions - 1; i > 0; i--) {
                    int j = random.nextInt(i + 1);
                    int temp = order[i];
                    order[i] = order[j];
                    order[j] = temp;
                }

                int[] result = new int[grassCount];
                System.arraycopy(order, 0, result, 0, grassCount);
                return result;
            }
        };
    }
}
