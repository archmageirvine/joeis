package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.transform.OddPrimeAndTwoTerms;

/**
 * A154940 Number of ways to express n as the sum of an odd prime, a Lucas number and a Catalan number.
 * @author Gregory Morse
 */
public class A154940 extends OddPrimeAndTwoTerms {

  /** Construct the sequence. */
  public A154940() {
    super(1, k -> Functions.LUCAS.z(k < 2 ? 1 - k : k),
      k -> Functions.CATALAN.z(k + 1L));
  }
}
