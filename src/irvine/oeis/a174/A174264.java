package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A174264 Irregular triangle T(n, k) = [x^k]( p(n, x) ), where p(n, x) = (1/x)*(1-x)^(3*n+1)*Sum_{k &gt;= 0} (k*(k+1)*(2*k+1)/6)^n*x^k and p(0, x) = 1, read by rows.
 * @author Gregory Morse
 */
public class A174264 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A174264() {
    super(0, 0, n -> n == 0 ? new Z[] {Z.ONE} : squareSumNumerator(n));
  }
}
