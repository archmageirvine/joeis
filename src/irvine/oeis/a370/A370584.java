package irvine.oeis.a370;

import irvine.oeis.PrimeFactorSubsets;

/**
 * A370584 Number of subsets of {1..n} such that only one set can be obtained by choosing a different prime factor of each element.
 * @author Gregory Morse
 */
public class A370584 extends PrimeFactorSubsets {

  /** Construct the sequence. */
  public A370584() {
    super(Condition.UNIQUE, false);
  }
}
