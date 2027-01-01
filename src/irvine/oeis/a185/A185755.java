package irvine.oeis.a185;

import irvine.math.MemoryFunctionInt2;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A185755 Triangle: T(n,k) equals the coefficient of x^n*y^k in the n-th iteration of x*(1+xy)/(1-x), for n&gt;=1, 0&lt;=k&lt;n, as read by rows.
 * @author Gregory Morse
 */
public class A185755 extends BaseTriangle {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /** Construct the sequence. */
  public A185755() {
    super(1, 1, 0);
  }

  // With F the previous iterate and G the current one, G = F + F*(G + y*F).
  private final MemoryFunctionInt2<Polynomial<Z>> mIterates = new MemoryFunctionInt2<>() {
    @Override
    protected Polynomial<Z> compute(final int m, final int n) {
      if (m == 0) {
        return n == 1 ? RING.one() : RING.zero();
      }
      Polynomial<Z> sum = get(m - 1, n);
      for (int j = 1; j < n; ++j) {
        sum = RING.add(sum, RING.multiply(get(m - 1, j), RING.add(get(m, n - j), get(m - 1, n - j).shift(1))));
      }
      return sum;
    }
  };

  @Override
  public Z triangleElement(final int n, final int k) {
    return mIterates.get(n, n).coeff(k);
  }
}
