package irvine.oeis.a370;

import irvine.oeis.PrimeFactorSubsets;

/**
 * A370590 Number of maximal subsets of {1..n} containing n such that it is possible to choose a different prime factor of each element (choosable).
 * @author Gregory Morse
 */
public class A370590 extends PrimeFactorSubsets {

  /** Construct the sequence. */
  public A370590() {
    super(Condition.MAXIMAL, true);
  }
}
