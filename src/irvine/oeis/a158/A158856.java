package irvine.oeis.a158;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A158856 Triangle T(n, k) = coefficients of p(n, x), where p(n, x) = (1 - x^(2+floor((n-1)/2)))*(1 + (-1)^floor(n/2)*x^(1+floor(n/2))), read by rows.
 * @author Gregory Morse
 */
public class A158856 extends FinitePolynomialRows {

  private static Polynomial<Z> row(final int n) {
    final int m = n / 2;
    switch (n & 3) {
      case 0:
        return geometric(m + 1).substitutePower(2);
      case 1:
        return RING.multiply(geometric((m + 2) / 2).substitutePower(2), RING.onePlusXToTheN(m + 1));
      case 2:
        return RING.multiply(geometric((m + 1) / 2).substitutePower(2), RING.onePlusXToTheN(Z.NEG_ONE, m + 1));
      default:
        return RING.multiply(geometric((m + 1) / 2).substitutePower(2), RING.onePlusXToTheN(Z.NEG_ONE, m + 2));
    }
  }

  /** Construct the sequence. */
  public A158856() {
    super(0, 0, A158856::row);
  }
}
