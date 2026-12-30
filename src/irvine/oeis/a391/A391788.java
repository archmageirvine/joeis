package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A391788 Array read by antidiagonals: A(n,k) = phi(n+k) with k &gt;= 0 and A(0,0) = 0.
 * @author Gregory Morse
 */
public class A391788 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A391788() {
    super(0, 0, 0, -1, (n, k) -> n + k == 0 ? Z.ZERO : Functions.PHI.z(n + (long) k));
  }
}
