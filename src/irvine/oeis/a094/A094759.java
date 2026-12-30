package irvine.oeis.a094;

import irvine.math.function.Functions;

/**
 * A094759 Least k &lt;= n such that n*sigma(k) = k*sigma(n), where sigma(n) is the sum of divisors of n (A000203).
 * @author Gregory Morse
 */
public class A094759 extends A094758 {

  /** Construct the sequence. */
  public A094759() {
    super(n -> Functions.SIGMA1.z(n));
  }
}
