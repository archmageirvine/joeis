package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A318258 a(n) = [x] OmegaPolynomial(5, n). OmegaPolynomials are defined in A318146.
 * @author Gregory Morse
 */
public class A318258 extends Sequence0 {

  private final A318253 mAndre = new A318253();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mAndre.tangent(5, mN);
  }
}
