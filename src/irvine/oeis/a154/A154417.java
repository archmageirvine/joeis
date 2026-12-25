package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.transform.OddPrimeAndTwoTerms;

/**
 * A154417 Number of ways to express n as the sum of an odd prime, a positive Fibonacci number and half of a positive Fibonacci number.
 * @author Gregory Morse
 */
public class A154417 extends OddPrimeAndTwoTerms {

  /** Construct the sequence. */
  public A154417() {
    super(1, k -> Functions.FIBONACCI.z(k + 2L),
      k -> Functions.FIBONACCI.z(3L * k + 3).divide2());
  }
}
