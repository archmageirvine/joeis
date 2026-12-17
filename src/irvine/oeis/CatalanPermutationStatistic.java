package irvine.oeis;

import java.util.function.Function;

import irvine.math.z.Z;
import irvine.oeis.a014.A014137;

/**
 * Statistics on successive Catalan blocks of a signature permutation.
 * @author Gregory Morse
 */
public class CatalanPermutationStatistic extends A014137 {

  private final Sequence mPermutation;
  private final Function<int[], Z> mStatistic;
  private int mStart = 0;

  /**
   * Construct the sequence.
   * @param permutation zero-based permutation preserving Catalan blocks
   * @param statistic function on a permutation of zero-based indices
   */
  protected CatalanPermutationStatistic(final Sequence permutation, final Function<int[], Z> statistic) {
    mPermutation = permutation;
    mStatistic = statistic;
  }

  @Override
  public Z next() {
    final int end = super.next().intValueExact();
    final int[] p = new int[end - mStart];
    for (int i = 0; i < p.length; ++i) {
      p[i] = mPermutation.next().intValueExact() - mStart;
    }
    mStart = end;
    return mStatistic.apply(p);
  }
}
