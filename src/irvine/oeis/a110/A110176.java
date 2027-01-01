package irvine.oeis.a110;

import irvine.math.function.Functions;

/**
 * A110176 Least k such that sigma(n) = sigma(k) + sigma(n-k) for 0&lt;k&lt;n, or 0 if there is no such k, where sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A110176 extends A110173 {

  /** Construct the sequence. */
  public A110176() {
    super(Functions.SIGMA1, true, false);
  }
}
