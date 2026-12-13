package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.partition.MultidimensionalIntegerPartition;
import irvine.math.z.Z;

/**
 * Plane or solid partitions by the multiplicities of their positive heights.
 * @author Gregory Morse
 */
public final class CompositionShapeChains {
  private final int mDimensions;
  private final List<List<Set<List<Integer>>>> mShapes = new ArrayList<>();

  /**
   * Choose the dimension of the horizontal layers.
   * @param dimensions 2 for plane partitions or 3 for solid partitions
   */
  public CompositionShapeChains(final int dimensions) {
    mDimensions = dimensions;
    mShapes.add(List.of(Set.of()));
  }

  private List<Set<List<Integer>>> shapes(final int volume) {
    while (mShapes.size() <= volume) {
      final List<Set<List<Integer>>> shapes = new ArrayList<>();
      new MultidimensionalIntegerPartition(mShapes.size(), mDimensions - 1).generate(nodes -> {
        final Set<List<Integer>> points = new HashSet<>();
        for (int j = 1; j < nodes[0].length; ++j) {
          final List<Integer> cell = new ArrayList<>(mDimensions);
          for (int d = 0; d < mDimensions; ++d) {
            cell.add(nodes[d][j]);
          }
          points.add(cell);
        }
        shapes.add(points);
      });
      mShapes.add(shapes);
    }
    return mShapes.get(volume);
  }

  /**
   * Count partitions with prescribed positive-height multiplicities.
   * @param multiplicities counts starting at the greatest height
   * @return the number of partitions
   */
  public Z count(final int[] multiplicities) {
    // Successive superlevel sets are nested ideals at cumulative sizes.
    Map<Set<List<Integer>>, Z> current = Map.of(Set.of(), Z.ONE);
    int volume = 0;
    Z total = Z.ONE;
    for (final int part : multiplicities) {
      volume += part;
      final Map<Set<List<Integer>>, Z> next = new HashMap<>();
      total = Z.ZERO;
      for (final Set<List<Integer>> outer : shapes(volume)) {
        Z ways = Z.ZERO;
        for (final Map.Entry<Set<List<Integer>>, Z> entry : current.entrySet()) {
          if (outer.containsAll(entry.getKey())) {
            ways = ways.add(entry.getValue());
          }
        }
        if (!ways.isZero()) {
          next.put(outer, ways);
          total = total.add(ways);
        }
      }
      current = next;
    }
    return total;
  }
}
