package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A372230 Triangular array read by rows. T(n,k) is the number of size k circuits in the linear matroid M[A] where A is the n X 2^n-1 matrix whose columns are the nonzero vectors in GF(2)^n, n&gt;=2, 3&lt;=k&lt;=n+1.
 * @author Gregory Morse
 */
public class A372230 extends BaseTriangle {

  /** Construct the sequence. */
  public A372230() {
    super(2, 2, 3);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    // Any ordering of a circuit starts with k-1 independent vectors.
    // The remaining vector is their sum.
    final Z q = Z.ONE.shiftLeft(n);
    Z count = Z.ONE;
    for (int j = 0; j < k - 1; ++j) {
      count = count.multiply(q.subtract(Z.ONE.shiftLeft(j)));
    }
    return count.divide(Functions.FACTORIAL.z(k));
  }
}
