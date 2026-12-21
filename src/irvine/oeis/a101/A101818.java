package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A101818 Triangle read by rows: (1/n)*T(n,h), where T(n,h) is the array in A101817.
 * @author Gregory Morse
 */
public class A101818 extends LambdaTriangle {

  /** Construct the sequence. */
  public A101818() {
    super(1, 1, 1, (n, k) -> Functions.STIRLING2.z(n, k).multiply(Functions.FALLING_FACTORIAL.z(n - 1, k - 1)));
  }
}
