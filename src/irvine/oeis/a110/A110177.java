package irvine.oeis.a110;

import irvine.math.function.Functions;

/**
 * A110177 Number of solutions 0&lt;k&lt;n to the equation sigma(n) = sigma(k) + sigma(n-k), where sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A110177 extends A110173 {

  /** Construct the sequence. */
  public A110177() {
    super(Functions.SIGMA1, false, true);
  }
}
