package irvine.oeis.a067;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A067924 Triangle read by rows in which the n-th row gives degrees of irreducible representations of symmetric group S_n (cf. A060240) but now rows are sorted as indicated in A059797 with p(n) terms on each row, where p(n) = A000041(n).
 * @author Gregory Morse
 */
public class A067924 extends Sequence1 {

  private final Deque<Z> mRow = new ArrayDeque<>();
  private int mN = 0;

  // Extend the top row and the first column of an initial shape.
  private void append(final int[] shape, final int extra) {
    for (int k = 0; k <= extra; ++k) {
      final int[] p = Arrays.copyOf(shape, shape.length + k);
      p[0] += extra - k;
      Arrays.fill(p, shape.length, p.length, 1);
      mRow.addLast(IntegerPartition.numStandardYoungTableaux(p));
    }
  }

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      // Hooks first, then the initial shapes of A053445 in decreasing lexicographic order at each size.
      append(new int[] {1}, mN++);
      for (int k = 4; k <= mN; ++k) {
        final IntegerPartition parts = new IntegerPartition(k);
        int[] p;
        while ((p = parts.next()) != null) {
          if (p.length > 1 && p[0] == p[1] && p[p.length - 1] > 1) {
            append(p, mN - k);
          }
        }
      }
    }
    return mRow.removeFirst();
  }
}
