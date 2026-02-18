package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class NewPostOfficeStorageImpl implements NewPostOfficeStorage {
    private final List<Box> storage = new ArrayList<>();

    @Override
    public boolean acceptBox(Box box) {
        if (box == null)
            throw new NullPointerException("Box cannot be null");

        return storage.add(box);
    }

    @Override
    public boolean acceptAllBoxes(Collection<Box> boxes) {
        if (boxes == null)
            throw new NullPointerException("Collection of boxes cannot be null");

        for (Box box : boxes)
            if (box == null)
                throw new NullPointerException("Box in collection cannot be null");

        try {
            storage.addAll(boxes);
            return true;
        } catch (Exception e) {
            storage.removeAll(boxes);
            return false;
        }
    }

    @Override
    public boolean carryOutBoxes(Collection<Box> boxes) {
        if (boxes == null)
            throw new NullPointerException("Collection of boxes cannot be null");

        for (Box box : boxes)
            if (box == null)
                throw new NullPointerException("Box in collection cannot be null");

        boolean allRemoved = true;
        for (Box box : boxes) {
            boolean removed = false;
            Iterator<Box> iterator = storage.iterator();
            while (iterator.hasNext()) {
                Box storedBox = iterator.next();
                if (storedBox == box) {
                    iterator.remove();
                    removed = true;
                    break;
                }
            }
            if (!removed) {
                allRemoved = false;
            }
        }
        return allRemoved;
    }

    @Override
    public List<Box> carryOutBoxes(Predicate<Box> predicate) {
        if (predicate == null)
            throw new NullPointerException("Predicate cannot be null");

        List<Box> removedBoxes = new ArrayList<>();
        Iterator<Box> iterator = storage.iterator();
        while (iterator.hasNext()) {
            Box box = iterator.next();
            if (predicate.test(box)) {
                removedBoxes.add(box);
                iterator.remove();
            }
        }
        return removedBoxes;
    }

    @Override
    public List<Box> getAllWeightLessThan(double weight) {
        List<Box> lessThanBoxes = new ArrayList<>();
        for (Box box : storage) {
            if (box.weight < weight)
                lessThanBoxes.add(box);
        }

        return lessThanBoxes;
    }

    @Override
    public List<Box> getAllCostGreaterThan(BigDecimal cost) {
        List<Box> greaterThan = new ArrayList<>();
        for (Box box : storage) {
            if (box.cost.compareTo(cost) > 0)
                greaterThan.add(box);
        }

        return greaterThan;
    }

    @Override
    public List<Box> getAllVolumeGreaterOrEqual(double volume) {
        List<Box> greaterOrEqual = new ArrayList<>();
        for (Box box : storage) {
            if (box.volume >= volume) {
                greaterOrEqual.add(box);
            }
        }
        return greaterOrEqual;
    }

    @Override
    public List<Box> searchBoxes(Predicate<Box> predicate) {
        if (predicate == null)
            throw new NullPointerException("Predicate cannot be null");

        List<Box> boxes = new ArrayList<>();
        for (Box box : storage) {
            if (predicate.test(box))
                boxes.add(box);
        }
        return boxes;
    }

    @Override
    public void updateOfficeNumber(Predicate<Box> predicate, int newOfficeNumber) {
        if (predicate == null)
            throw new NullPointerException("Predicate cannot be null");

        for (Box box : storage) {
            if (predicate.test(box))
                box.office = newOfficeNumber;
        }
    }
}