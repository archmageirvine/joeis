package irvine.oeis.triangle;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.IrrationalBeattySequence;

/**
 * Ranks of the sums i+j*r, i,j &gt;= 1, read by antidiagonals.
 * @author Gregory Morse
 */
public class BeattyRankArray extends Triangle {
  private final IrrationalBeattySequence mSlope;
  private final boolean mTranspose;

  /**
   * Construct the array.
   * @param slope positive irrational number r
   * @param transpose whether to exchange the two coordinates
   */
  public BeattyRankArray(final CR slope, final boolean transpose) {
    super(1);
    mSlope = new IrrationalBeattySequence(0, slope);
    mTranspose = transpose;
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final long i = (mTranspose ? n - k : k) + 1L;
    long delta = mTranspose ? k : n - k;
    Z result = Z.ZERO;
    // At fixed j' there are max(0, i+floor((j-j')*r)) allowed i'.
    for (Z eligible = mSlope.a(delta).add(i); eligible.signum() > 0;
         eligible = mSlope.a(--delta).add(i)) {
      result = result.add(eligible);
    }
    return result;
  }
}
