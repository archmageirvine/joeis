package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A090888 Matrix defined by a(n,k) = 3^n*Fibonacci(k) - 2^n*Fibonacci(k-2), read by antidiagonals.
 * @author Gregory Morse
 */
public class A090888 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A090888() {
    super(0, 0, 0, 1, (n, k) -> Z.THREE.pow(n).multiply(Functions.FIBONACCI.z(k)).subtract(Z.ONE.shiftLeft(n).multiply(Functions.FIBONACCI.z(Z.valueOf(k).subtract(2)))));
  }
}
