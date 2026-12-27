package irvine.oeis.a210;

import irvine.math.MemoryFunction2;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A210913 Number of transitive reflexive early confluent binary relations R on n labeled elements where |{y : xRy}| &lt;= 5 for all x.
 * @author Georg Fischer
 * @author Sean A. Irvine
 */
public class A210913 extends AbstractSequence {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private int mN; // current index
  private int mCol; // column number

  /** Construct the sequence. */
  public A210913() {
    this(0, 5);
  }

  /**
   * Generic constructor with parameter.
   * @param offset first index
   * @param col column number
   */
  public A210913(final int offset, final int col) {
    super(offset);
    mCol = col;
    mN = -1;
  }

  // The exponent has e.g.f. Sum_{m=1..k} x^m/m! * T_{k-m}(x).
  private Z exponent(final int k, final int n) {
    Z sum = Z.ZERO;
    for (int m = 1; m <= Math.min(k, n); ++m) {
      sum = sum.add(Binomial.binomial(n, m).multiply(mT.get(k - m, n - m)));
    }
    return sum;
  }

  private final MemoryFunction2<Integer, Z> mT = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer k, final Integer n) {
      if (n == 0) {
        return Z.ONE;
      }
      Z sum = Z.ZERO;
      for (int j = 1; j <= n; ++j) {
        sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(exponent(k, j)).multiply(get(k, n - j)));
      }
      return sum;
    }
  };

  /** The triangle of polynomials. */
  public Polynomial<Q> t(final int k, final int n) {
    final Polynomial<Q> p = RING.empty();
    if (k >= 0) {
      for (int j = 0; j <= n; ++j) {
        p.add(new Q(mT.get(k, j), Functions.FACTORIAL.z(j)));
      }
    }
    return p;
  }

  @Override
  public Z next() {
    return mT.get(mCol, ++mN);
  }
}
