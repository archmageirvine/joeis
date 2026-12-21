package irvine.oeis.a158;

import irvine.math.z.Z;

/**
 * A158261 a(n) = coefficient of x^n in the (2^(n-1))-th iteration of x+x^2 for n&gt;=1.
 * @author Gregory Morse
 */
public class A158261 extends A158260 {

  /** Construct the sequence. */
  public A158261() {
    super(1);
  }

  @Override
  protected Z term(final int n) {
    return coeff(n, Z.ONE.shiftLeft(n - 1));
  }
}
