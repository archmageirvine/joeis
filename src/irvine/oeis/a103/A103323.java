package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A103323 Square array T(n,k) read by antidiagonals: powers of Fibonacci numbers.
 * @author Gregory Morse
 */
public class A103323 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A103323() {
    super(1, 1, 1, 1, (n, k) -> Functions.FIBONACCI.z(k).pow(n));
  }
}
