package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.transform.OddPrimeAndTwoTerms;

/**
 * A154404 Number of ways to express n as the sum of an odd prime, a positive Fibonacci number and a Catalan number.
 * @author Gregory Morse
 */
public class A154404 extends OddPrimeAndTwoTerms {

  /** Construct the sequence. */
  public A154404() {
    super(1, k -> Functions.FIBONACCI.z(k + 2L),
      k -> Functions.CATALAN.z(k + 1L));
  }
}
