package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A378277 Denominators in a harmonic triangle, based on products of Fibonacci numbers.
 * @author Gregory Morse
 */
public class A378277 extends LambdaTriangle {

  /** Construct the sequence. */
  public A378277() {
    super(1, 1, 1, (n, k) -> Functions.FIBONACCI.z(k).multiply(Functions.FIBONACCI.z(k.equals(n) ? k + 1 : k + 2)));
  }
}
