package irvine.oeis.a390;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.CompositionParts;

/**
 * A390674 Numbers k &gt; 0 such that the k-th composition in standard order has all equal first sums.
 * @author Gregory Morse
 */
public class A390674 extends AbstractSequence {
  private final Deque<Z> mRanks = new ArrayDeque<>();
  private int mWeight = 0;

  /** Construct the sequence. */
  public A390674() {
    super(1);
  }

  @Override
  public Z next() {
    if (mRanks.isEmpty()) {
      ++mWeight;
      final Set<Z> row = new TreeSet<>();
      row.add(Z.ONE.shiftLeft(mWeight - 1));
      // Equal adjacent sums force every other part to repeat.
      for (int length = 2; length <= mWeight; ++length) {
        final int even = length / 2;
        final int odd = length - even;
        for (int a = 1; a <= (mWeight - even) / odd; ++a) {
          final int remainder = mWeight - odd * a;
          if (remainder % even == 0) {
            final int[] parts = new int[length];
            for (int j = 0; j < length; ++j) {
              parts[j] = (j & 1) == 0 ? a : remainder / even;
            }
            row.add(CompositionParts.rank(parts));
          }
        }
      }
      mRanks.addAll(row);
    }
    return mRanks.remove();
  }
}
