package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.transform.OddPrimeAndTwoTerms;

/**
 * A154364 Number of ways to express n as the sum of an odd prime, a positive Pell number and a companion Pell number.
 * @author Gregory Morse
 */
public class A154364 extends OddPrimeAndTwoTerms {

  /** Construct the sequence. */
  public A154364() {
    super(1, k -> Functions.PELL.z(k + 1L),
      k -> Functions.PELL.z(k + 1L).add(Functions.PELL.z(k)).multiply2());
  }
}
