package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A144154 A Fibonacci triangle, row sums = A023610.
 * @author Gregory Morse
 */
public class A144154 extends LambdaTriangle {

  /** Construct the sequence. */
  public A144154() {
    super(1, 1, 1, (n, k) -> Functions.FIBONACCI.z(n - k + 2).multiply(Functions.FIBONACCI.z(k)));
  }
}
