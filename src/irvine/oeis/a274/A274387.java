package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A274387 A diagonal of rectangular array A274391 of coefficients in functions that satisfy W_n(x) = W_{n-1}(x)^W_n(x), with W_0(x) = exp(x).
 * @author Gregory Morse
 */
public class A274387 extends Sequence0 {

  private final A274391 mSeq = new A274391();
  private int mN = -1;

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ONE : mSeq.coefficient(mN - 1, mN);
  }
}
