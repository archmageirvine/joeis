package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A377664 a(n) = Sum_{j=0..n} binomial(n, j)*Euler(j, 0)*(2*n)^j. Main diagonal of A377666.
 * @author Gregory Morse
 */
public class A377664 extends Sequence0 {

  private final A377666 mA = new A377666();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mA.a(mN, mN);
  }
}
