package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A165890 Irregular triangle T(n, k) = [x^k]( p(n, x) ), where p(n, x) = ( (1-x)^(n+1) * Sum_{k &gt;= 0} (2*k+1)^(n-1)*x^k )^2, read by rows.
 * @author Gregory Morse
 */
public class A165890 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A165890() {
    super(0, 0, n -> n == 0 ? new Z[] {Z.ONE} : square(product(affine(n - 1, 2, 1), new Z[] {Z.ONE, Z.NEG_ONE})));
  }
}
