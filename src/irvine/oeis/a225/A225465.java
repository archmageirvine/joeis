package irvine.oeis.a225;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A225465 Triangular array read by rows: T(n, k) is the number of rooted forests on {1, 2, ..., n} in which one tree has been specially designated that contain exactly k trees; n &gt;= 1, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A225465 extends BaseTriangle {
  /** Construct the sequence. */
  public A225465() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Binomial.binomial(n - 1, k - 1).multiply(Z.valueOf(n).pow(n - k)).multiply(k);
  }
}
