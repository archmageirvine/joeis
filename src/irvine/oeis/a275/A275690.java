package irvine.oeis.a275;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A275690 G.f. A(x) satisfies: 1 = ...(((((A(x) - x)^(1/3) - x^2)^(1/3) - x^3)^(1/3) - x^4)^(1/3) - x^5)^(1/3) -...- x^n)^(1/3) -..., an infinite series of nested cube roots.
 * @author Gregory Morse
 */
public class A275690 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mPower;
  private final int mStart;
  private int mN = -1;

  protected A275690(final int power, final int start) {
    mPower = power;
    mStart = start;
  }

  /** Construct the sequence. */
  public A275690() {
    this(3, 1);
  }

  @Override
  public Z next() {
    Polynomial<Z> f = RING.one();
    for (int k = ++mN; k >= mStart; --k) {
      f = RING.add(RING.pow(f, mPower, mN), RING.one().shift(k));
    }
    return f.coeff(mN);
  }
}
