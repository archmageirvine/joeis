package irvine.oeis.a168;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A168557 Triangle T(n,k) read by rows: coefficient [x^k] of the polynomial (-1)^n*((x + 1)^n - x^n + 1), 0 &lt;= k &lt;= max(0, n - 1).
 * @author Gregory Morse
 */
public class A168557 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A168557() {
    super(0, 0, n -> RING.multiply(RING.subtract(RING.add(power(Polynomial.create(1, 1), n), RING.one()), RING.monomial(Z.ONE, n)), Z.NEG_ONE.pow(n)));
  }
}
