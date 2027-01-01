package irvine.oeis.a107;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A107755 Numbers k such that Sum_{j=1..k} Catalan(j) == 0 (mod 3).
 * @author Gregory Morse
 */
public class A107755 extends Sequence1 {

  private long mN;
  private long mSum;

  private boolean step() {
    ++mN;
    mSum = (mSum + Binomial.binomial(2 * mN, mN, 3) - Binomial.binomial(2 * mN, mN - 1, 3)) % 3;
    return mSum == 0;
  }

  @Override
  public Z next() {
    while (!step()) {
      // Advance to a multiple of three.
    }
    return Z.valueOf(mN);
  }
}
