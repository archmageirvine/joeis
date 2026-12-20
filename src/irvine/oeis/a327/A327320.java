package irvine.oeis.a327;

import java.util.ArrayList;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A327320 Triangular array read by rows: row n shows the coefficients of the polynomial p(x,n) constructed as in Comments; these polynomials form a strong divisibility sequence.
 * @author Gregory Morse
 */
public class A327320 extends Triangle {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mNumerator;
  private final int mDenominator;
  private int mPolynomialRow = -1;
  private Polynomial<Z> mPolynomial;

  protected A327320(final int numerator, final int denominator) {
    super(1);
    mNumerator = numerator;
    mDenominator = denominator;
  }

  /** Construct the sequence. */
  public A327320() {
    this(2, 1);
  }

  private static Polynomial<Z> primitivePart(final int n, final int a, final int b) {
    // Clearing the common factor from the two powers gives (a*x+a)^n - (a*x-b)^n.
    final Z aa = Z.valueOf(a);
    final Z bb = Z.valueOf(-b);
    final ArrayList<Z> coefficients = new ArrayList<>(n);
    Z content = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      final Z coeff = Binomial.binomial(n, k).multiply(aa.pow(k)).multiply(aa.pow(n - k).subtract(bb.pow(n - k)));
      coefficients.add(coeff);
      content = content.gcd(coeff);
    }
    for (int k = 0; k < n; ++k) {
      coefficients.set(k, coefficients.get(k).divide(content));
    }
    return RING.create(coefficients);
  }

  /**
   * Evaluate the primitive power difference with sqrt(a/b) as the parameter.
   * @param n positive power
   * @param a numerator
   * @param b denominator
   * @param x evaluation point
   * @return the polynomial value
   */
  public static Z value(final long n, final int a, final int b, final int x) {
    return RING.eval(primitivePart(Math.toIntExact(n), a, b), Z.valueOf(x));
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (mPolynomialRow != n) {
      mPolynomial = primitivePart(n + 1, mNumerator, mDenominator);
      mPolynomialRow = n;
    }
    return mPolynomial.coeff(k);
  }
}
