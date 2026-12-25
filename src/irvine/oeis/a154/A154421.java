package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.transform.OddPrimeAndTwoTerms;

/**
 * A154421 Number of ways to express n as the sum of an odd prime, a positive Fibonacci number and an even Lucas number.
 * @author Gregory Morse
 */
public class A154421 extends OddPrimeAndTwoTerms {

  /** Construct the sequence. */
  public A154421() {
    super(1, k -> Functions.FIBONACCI.z(k + 2L),
      k -> Functions.LUCAS.z(3L * k));
  }
}
