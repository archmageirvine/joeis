package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.a331.A331762;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A332352 Triangle read by rows: T(m,n) = Sum_{-m&lt;i&lt;m, -n&lt;j&lt;n, gcd{i,j}=2} (m-|i|)*(n-|j|), m &gt;= n &gt;= 1.
 * @author Gregory Morse
 */
public class A332352 extends LambdaTriangle {

  static Z count(final int m, final int n) {
    // The four quadrants, followed by the two coordinate axes.
    return A331762.weighted(m - 1, n - 1, 2).multiply(4)
      .add(Z.valueOf(m).multiply(Math.max(0, n - 2)).multiply2())
      .add(Z.valueOf(n).multiply(Math.max(0, m - 2)).multiply2());
  }

  /** Construct the sequence. */
  public A332352() {
    super(1, 1, 1, A332352::count);
  }
}
