package irvine.oeis.a194;

import irvine.math.z.Z;
import irvine.oeis.a158.A158260;

/**
 * A194972 a(n) equals the coefficient of x^n in the (2*n-1)-th iteration of x+x^2 for n&gt;=1.
 * @author Gregory Morse
 */
public class A194972 extends A158260 {

  /** Construct the sequence. */
  public A194972() {
    super(1);
  }

  @Override
  protected Z term(final int n) {
    return coeff(n, Z.valueOf(2L * n - 1));
  }
}
