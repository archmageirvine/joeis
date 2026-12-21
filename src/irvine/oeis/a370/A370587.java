package irvine.oeis.a370;

import irvine.oeis.PrimeFactorSubsets;

/**
 * A370587 Number of subsets of {1..n} containing n such that it is not possible to choose a different prime factor of each element (non-choosable).
 * @author Gregory Morse
 */
public class A370587 extends PrimeFactorSubsets {

  /** Construct the sequence. */
  public A370587() {
    super(Condition.NONE, true);
  }
}
