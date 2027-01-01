package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A094566 Triangle of binary products of Fibonacci numbers.
 * @author Gregory Morse
 */
public class A094566 extends LambdaTriangle {

  /** Construct the sequence. */
  public A094566() {
    super(1, 1, 1, (n, k) -> {
      final long i = 2L * k <= n ? 2L * k : 2L * k - 1;
      return Functions.FIBONACCI.z(i).multiply(Functions.FIBONACCI.z(2L * n - i));
    });
  }
}
