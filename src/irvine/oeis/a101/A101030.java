package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A101030 Triangle read by rows: T(n,k) = number of functions from an n-element set into but not onto a k-element set.
 * @author Gregory Morse
 */
public class A101030 extends LambdaTriangle {

  /** Construct the sequence. */
  public A101030() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k).pow(n).subtract(Functions.STIRLING2.z(n, k).multiply(Functions.FACTORIAL.z(k))));
  }
}
