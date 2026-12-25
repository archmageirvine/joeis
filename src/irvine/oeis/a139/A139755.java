package irvine.oeis.a139;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A139755 Table of q-derangement numbers of type A, by rows.
 * @author Gregory Morse
 */
public class A139755 extends FinitePolynomialRows {

  private static Polynomial<Z> row(final int n) {
    Polynomial<Z> value = RING.one();
    for (int k = 1; k <= n; ++k) {
      value = RING.add(RING.multiply(value, geometric(k)),
        RING.monomial(Z.NEG_ONE.pow(k), Math.toIntExact(k * (k - 1L) / 2)));
    }
    return value.shift(-1);
  }

  /** Construct the sequence. */
  public A139755() {
    super(1, 2, A139755::row);
  }
}
