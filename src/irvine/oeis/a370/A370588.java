package irvine.oeis.a370;

import irvine.oeis.PrimeFactorSubsets;

/**
 * A370588 Number of subsets of {1..n} containing n such that only one set can be obtained by choosing a different prime factor of each element.
 * @author Gregory Morse
 */
public class A370588 extends PrimeFactorSubsets {

  /** Construct the sequence. */
  public A370588() {
    super(Condition.UNIQUE, true);
  }
}
