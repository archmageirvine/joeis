package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.oeis.transform.OddPrimeAndTwoTerms;

/**
 * A155114 Number of ways to express n as the sum of an odd prime, a positive Fibonacci number and twice a positive Fibonacci number.
 * @author Gregory Morse
 */
public class A155114 extends OddPrimeAndTwoTerms {

  /** Construct the sequence. */
  public A155114() {
    super(1, k -> Functions.FIBONACCI.z(k + 2L),
      k -> Functions.FIBONACCI.z(k + 2L).multiply2());
  }
}
