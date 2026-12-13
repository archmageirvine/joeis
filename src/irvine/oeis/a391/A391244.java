package irvine.oeis.a391;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a065.A065621;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A391244 Triangular table T(n,k) = A048720(n, A065621(k)), n &gt;= 1, 1 &lt;= k &lt;= n, read by rows.
 * @author Gregory Morse
 */
public class A391244 extends LambdaTriangle {

  private static final A065621 MULTIPLIERS = new A065621();

  static Z product(final int n, final int k) {
    return BinaryPolynomial.multiply(Z.valueOf(n), MULTIPLIERS.a(k));
  }

  /** Construct the sequence. */
  public A391244() {
    super(1, 1, 1, A391244::product);
  }
}
