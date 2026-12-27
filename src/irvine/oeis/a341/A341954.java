package irvine.oeis.a341;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A341954 G.f. A(x) satisfies: A(x) = 1/((1-x*B(x)^2)*(1-x*C(x)^3)) such that B(x) = 1/((1-x*A(x))*(1-x*C(x)^3)) and C(x) = 1/((1-x*A(x))*(1-x*B(x)^2)) are the g.f.s of A341955 and A341956, respectively.
 * @author Gregory Morse
 */
public class A341954 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z> mA = RING.empty();
  private final Polynomial<Z> mB = RING.empty();
  private final Polynomial<Z> mC = RING.empty();
  private final Polynomial<Z> mResult;

  protected A341954(final int index) {
    mResult = index == 0 ? mA : index == 1 ? mB : mC;
  }

  // If f = 1/((1-x*g)(1-x*h)), then f = 1 + x*f*(g+h-x*g*h).
  private static Z coefficient(final Polynomial<Z> f, final Polynomial<Z> g, final Polynomial<Z> h, final int n) {
    return RING.multiply(f, RING.subtract(RING.add(g, h), RING.multiply(g, h, n).shift(1)), n).coeff(n);
  }

  @Override
  public Z next() {
    final int n = mA.size() - 1;
    if (n < 0) {
      mA.add(Z.ONE);
      mB.add(Z.ONE);
      mC.add(Z.ONE);
      return Z.ONE;
    }
    final Polynomial<Z> b = RING.pow(mB, 2, n);
    final Polynomial<Z> c = RING.pow(mC, 3, n);
    mB.add(coefficient(mB, mA, c, n));
    mC.add(coefficient(mC, mA, b, n));
    mA.add(coefficient(mA, b, c, n));
    return mResult.coeff(n + 1);
  }

  /** Construct the sequence. */
  public A341954() {
    this(0);
  }
}
