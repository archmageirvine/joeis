package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.a158.A158260;

/**
 * A194971 a(n) equals the coefficient of x^(2*n-1) in the n-th iteration of x+x^2 for n&gt;=1.
 * @author Gregory Morse
 */
public class A194971 extends A158260 {

  /** Construct the sequence. */
  public A194971() {
    super(1);
  }

  @Override
  protected Z term(final int n) {
    return coeff(2 * n - 1, Z.valueOf(n));
  }
}
