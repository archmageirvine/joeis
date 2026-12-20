package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A128398 Numbers k such that k^2 divides 18^k - 1.
 * @author Georg Fischer
 */
public class A128398 extends Sequence1 {

  private static final Z BASE = Z.valueOf(18);
  private static final Z P = BASE.subtract(1);
  // 18^17 - 1 = 17^2 * q, with q prime.
  private static final Z Q = BASE.pow(P).subtract(1).divide(P.square());
  private static final Z STEP = P.multiply(Q);
  private Z mK = Z.ZERO;

  @Override
  public Z next() {
    // The order of 18 modulo each prime divisor divides both k and
    // that prime minus 1. Thus the least prime divisor is 17, with
    // exponent exactly 1 by lifting the exponent. The next must be q.
    while (true) {
      if (mK.isZero()) {
        mK = Z.ONE;
      } else if (mK.isOne()) {
        mK = P;
      } else if (mK.equals(P)) {
        mK = STEP;
      } else if (mK.equals(STEP)) {
        mK = STEP.multiply(Q);
      } else {
        mK = mK.add(STEP);
      }
      if (mK.isOne() || BASE.modPow(mK, mK.square()).isOne()) {
        return mK;
      }
    }
  }
}
