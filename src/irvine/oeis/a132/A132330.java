package irvine.oeis.a132;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A132330 G.f.: A(x) = 1 + x*(A_2)^3; A_2 = 1 + x^2*(A_3)^3; A_3 = 1 + x^3*(A_4)^3; ... A_n = 1 + x^n*(A_{n+1})^3 for n&gt;=1 with A_1 = A(x).
 * @author Gregory Morse
 */
public class A132330 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mPower;
  private int mN = -1;

  protected A132330(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A132330() {
    this(1);
  }

  @Override
  public Z next() {
    Polynomial<Z> f = RING.one();
    for (int k = ++mN; k >= 1; --k) {
      f = RING.add(RING.one(), RING.pow(f, 3, mN - k).shift(k));
    }
    return RING.pow(f, mPower, mN).coeff(mN);
  }
}
