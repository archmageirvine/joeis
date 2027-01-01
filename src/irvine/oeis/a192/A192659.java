package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A192659 Alternating partial sums of the Floor-Sqrt transform of central binomial coefficients.
 * @author Gregory Morse
 */
public class A192659 extends Sequence0 {

  private Z mA = Z.ZERO;
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    mA = Functions.BINOMIAL.z(2L * mN, mN).sqrt().subtract(mA);
    return mA;
  }
}
