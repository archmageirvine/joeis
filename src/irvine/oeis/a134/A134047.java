package irvine.oeis.a134;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * A134047 a(n) = [x^n] G(x)^( 2^(n+1) ) / 4^n, where G(x) is the g.f. of A134046 such that G(x) satisfies: [x^n] G(x)^(2^n) = 4^n for n&gt;=0.
 * @author Gregory Morse
 */
public class A134047 extends A134046 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z> mG = RING.empty();
  private long mPower;
  private int mN = -1;

  protected A134047(final long power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A134047() {
    this(2);
  }

  @Override
  public Z next() {
    if (++mN > 0) {
      mPower = Math.multiplyExact(mPower, 2);
    }
    mG.add(super.next());
    return RING.pow(mG, mPower, mN).coeff(mN).shiftRight(2 * mN);
  }
}
