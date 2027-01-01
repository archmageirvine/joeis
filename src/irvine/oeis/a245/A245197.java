package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A245197 Numbers n where tau(n) and n-tau(n) are perfect squares, with tau(n) the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A245197 extends Sequence1 {

  private long mRoot;
  private long mK;

  @Override
  public Z next() {
    // For n = r^2 + k^2, k^2 = tau(n) <= 2 sqrt(n), hence
    // k^2 <= 1 + sqrt(1 + 4r^2), at most 2r + 1 for r > 0.
    while (true) {
      if (++mK * mK > 2 * mRoot + 1) {
        ++mRoot;
        mK = 1;
      }
      // An odd divisor count occurs precisely at the next square.
      if (((mK & 1) != 0) == (mK * mK == 2 * mRoot + 1)) {
        final Z n = Z.valueOf(mRoot).square().add(mK * mK);
        if (Functions.SIGMA0.l(n) == mK * mK) {
          return n;
        }
      }
    }
  }
}
