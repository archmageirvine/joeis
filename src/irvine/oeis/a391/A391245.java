package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A391245 Triangular table T(n,k) = n*k if A048720(n, A065621(k)) = n*k, otherwise 0, read by rows for n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A391245 extends LambdaTriangle {

  private static Z entry(final int n, final int k) {
    final Z product = A391244.product(n, k);
    return product.equals(Z.valueOf((long) n * k)) ? product : Z.ZERO;
  }

  /** Construct the sequence. */
  public A391245() {
    super(1, 1, 1, A391245::entry);
  }
}
