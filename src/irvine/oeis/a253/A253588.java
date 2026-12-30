package irvine.oeis.a253;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A253588 Upward antidiagonals of array of all multiples of primorial(n), for each n&gt;0.
 * @author Gregory Morse
 */
public class A253588 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A253588() {
    super(1, 1, 1, 1, (n, k) -> Functions.PRIMORIAL_COUNT.z(n).multiply(k));
  }
}
