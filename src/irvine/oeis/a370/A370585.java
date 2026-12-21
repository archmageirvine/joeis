package irvine.oeis.a370;

import irvine.oeis.PrimeFactorSubsets;

/**
 * A370585 Number of maximal subsets of {1..n} such that it is possible to choose a different prime factor of each element.
 * @author Gregory Morse
 */
public class A370585 extends PrimeFactorSubsets {

  /** Construct the sequence. */
  public A370585() {
    super(Condition.MAXIMAL, false);
  }
}
