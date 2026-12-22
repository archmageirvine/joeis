package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A090657 Triangle read by rows: T(n,k) = number of functions from {1,2,...,n} to {1,2,...,n} such that the image contains exactly k elements (0&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A090657 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A090657() {
    super(0, 0, 0, (n, k) ->
      Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k))).multiply(Functions.FACTORIAL.z(k)));
  }
}
