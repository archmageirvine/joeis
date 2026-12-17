package irvine.oeis.a245;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A245002 Number of standard Young tableaux with n cells and 4 as last value in the first row.
 * @author Gregory Morse
 */
public class A245002 extends AbstractSequence {

  private final Map<List<Integer>, Z> mShapes = new HashMap<>();
  private final Map<List<Integer>, List<Z>> mCounts = new HashMap<>();
  private final Map<Integer, List<Z>> mPairs = new HashMap<>();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param k last entry of the first row
   */
  protected A245002(final int k) {
    super(k);
    // Transpose the tableau. At step k a new last row of length 1 is
    // created. Thereafter we can only extend one of the existing rows.
    final IntegerPartition part = new IntegerPartition(k - 1);
    int[] p;
    while ((p = part.next()) != null) {
      final List<Integer> start = new ArrayList<>();
      for (int i = 0; i < p.length; ++i) {
        start.add(p[i] + p.length - i);
      }
      start.add(1);
      mShapes.put(start, IntegerPartition.numStandardYoungTableaux(p));
    }
  }

  /** Construct the sequence. */
  public A245002() {
    this(4);
  }

  // Walks of two coordinates starting distance d apart that never meet.
  private Z pair(final int d, final int n) {
    if (d == 0) {
      return Z.ZERO;
    }
    if (d > n) {
      return Z.ONE.shiftLeft(n);
    }
    final List<Z> counts = mPairs.computeIfAbsent(d, key -> new ArrayList<>());
    while (counts.size() <= n) {
      final int j = counts.size();
      counts.add(j < d ? Z.ONE.shiftLeft(j) : pair(d - 1, j - 1).add(pair(d + 1, j - 1)));
    }
    return counts.get(n);
  }

  // The staircase shift makes the row lengths strictly decreasing.
  // By reflection, paths with a collision cancel in the signed sum over
  // endpoint orders. Expand the Pfaffian of the pairwise signs: in each
  // pairing the walks are independent, with their steps interleaved.
  private Z walks(final List<Integer> start, final int n) {
    final int r = start.size();
    if (r == 1) {
      return Z.ONE;
    }
    if (r == 2) {
      return pair(start.get(0) - start.get(1), n);
    }
    final List<Z> counts = mCounts.computeIfAbsent(start, key -> new ArrayList<>());
    while (counts.size() <= n) {
      final int steps = counts.size();
      Z total = Z.ZERO;
      final boolean odd = (r & 1) != 0;
      // For odd r choose the unpaired coordinate; otherwise pair the first.
      for (int i = odd ? 0 : 1; i < r; ++i) {
        final List<Integer> rest = new ArrayList<>(start);
        final int y = rest.remove(i);
        final int d = odd ? 0 : rest.remove(0) - y;
        Z choose = Z.ONE;
        Z sum = Z.ZERO;
        for (int j = 0; j <= steps; ++j) {
          final Z ways = odd ? Z.ONE : pair(d, j);
          sum = sum.add(choose.multiply(ways).multiply(walks(rest, steps - j)));
          choose = choose.multiply(steps - j).divide(j + 1);
        }
        total = ((i & 1) == 0) == odd ? total.add(sum) : total.subtract(sum);
      }
      counts.add(total);
    }
    return counts.get(n);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (final Map.Entry<List<Integer>, Z> e : mShapes.entrySet()) {
      sum = sum.add(e.getValue().multiply(walks(e.getKey(), mN)));
    }
    return sum;
  }
}
