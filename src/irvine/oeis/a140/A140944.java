package irvine.oeis.a140;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A140944 Triangle T(n,k) read by rows, the k-th term of the n-th differences of the Jacobsthal sequence A001045.
 * @author Gregory Morse
 */
public class A140944 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A140944() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.ONE.shiftLeft(k)).multiply(new Q(Z.valueOf(1)).subtract(new Q(Z.valueOf(-2))
        .pow(Z.valueOf(n).subtract(k).longValueExact()))).divide(3);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
