package irvine.oeis.a143;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A143947 Triangle read by rows: T(n,k) is the number of permutations of [n] for which the sum of the positions of the right-to-left minima is k (1 &lt;= k &lt;= n*(n+1)/2).
 * @author Gregory Morse
 */
public class A143947 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A143947() {
    super(1, 1, n -> product(1, n - 1, k -> RING.add(Polynomial.create(n - k), RING.monomial(Z.ONE, k))).shift(n - 1));
  }
}
