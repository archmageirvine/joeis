package irvine.oeis.a284;

import irvine.math.MemoryFunction1;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A284982 Triangle read by rows: coefficients of the Laplacian polynomial of the n-cycle graph C_n.
 * @author Gregory Morse
 */
public class A284982 extends BaseTriangle {
  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> TWO_MINUS_X = Polynomial.create(2, -1);
  private final MemoryFunction1<Polynomial<Z>> mPolynomials = new MemoryFunction1<>() {
    @Override
    protected Polynomial<Z> compute(final int n) {
      if (n < 2) {
        return n == 0 ? Polynomial.create(2) : TWO_MINUS_X;
      }
      return RING.subtract(RING.multiply(TWO_MINUS_X, get(n - 1)), get(n - 2));
    }
  };

  /** Construct the sequence. */
  public A284982() {
    super(1, 1, 0, n -> n + 2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return k == 0 ? Z.ZERO : mPolynomials.get(n).coeff(k);
  }
}
