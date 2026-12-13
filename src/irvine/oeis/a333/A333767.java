package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.base.RunsBaseSequence;

/**
 * A333767 Length of shortest run of zeros after a one in the binary expansion of n. a(0) = 0.
 * @author Gregory Morse
 */
public class A333767 extends RunsBaseSequence {

  /** Construct the sequence. */
  public A333767() {
    super(0);
  }

  @Override
  public Z next() {
    mK = mK.add(1);
    // Include empty gaps between adjacent ones, and the gap after the last one.
    if (mK.isZero() || mK.testBit(0) || !mK.and(mK.shiftRight(1)).isZero()) {
      return Z.ZERO;
    }
    final int[] runs = getRunLengths(mK, 2);
    int min = Integer.MAX_VALUE;
    for (int j = 1; j < runs.length; j += 2) {
      min = Math.min(min, runs[j]);
    }
    return min == Integer.MAX_VALUE ? Z.ZERO : Z.valueOf(min);
  }
}
