package irvine.oeis.a092;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A092565 Triangle of coefficients T(n,k) (n&gt;=0, 0&lt;=k&lt;=2*n), read by rows, where the n-th row polynomial equals the numerator of the n-th convergent of the continued fraction [1+x+x^2;1+x+x^2,1+x+x^2,...] for n&gt;0, with the zeroth row defined as T(0,0)=1.
 * @author Gregory Morse
 */
public class A092565 extends FinitePolynomialRows {

  private static Polynomial<Z> row(final int n) {
    final Polynomial<Z> factor = geometric(3);
    Polynomial<Z> current = RING.one();
    Polynomial<Z> previous = RING.zero();
    for (int k = 0; k < n; ++k) {
      final Polynomial<Z> next = RING.add(RING.multiply(factor, current), previous);
      previous = current;
      current = next;
    }
    return current;
  }

  /** Construct the sequence. */
  public A092565() {
    super(0, 0, A092565::row);
  }
}
