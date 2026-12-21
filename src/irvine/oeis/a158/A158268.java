package irvine.oeis.a158;

import irvine.math.z.Z;

/**
 * A158268 a(n) = coefficient of x^n in the (2^(n-1))-th iteration of x*C(x) where C(x) is the Catalan function (A000108), for n&gt;=1.
 * @author Gregory Morse
 */
public class A158268 extends A158260 {

  private final int mShift;

  A158268(final int shift) {
    super(1);
    mShift = shift;
  }

  /** Construct the sequence. */
  public A158268() {
    this(-1);
  }

  @Override
  protected Z term(final int n) {
    // x*C(x) is the inverse of x-x^2, conjugate to x+x^2 by negation.
    final Z c = coeff(n, Z.ONE.shiftLeft(n + mShift).negate());
    return (n & 1) == 0 ? c.negate() : c;
  }
}
