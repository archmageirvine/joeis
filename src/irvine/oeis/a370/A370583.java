package irvine.oeis.a370;

import irvine.oeis.PrimeFactorSubsets;

/**
 * A370583 Number of subsets of {1..n} such that it is not possible to choose a different prime factor of each element.
 * @author Gregory Morse
 */
public class A370583 extends PrimeFactorSubsets {

  /** Construct the sequence. */
  public A370583() {
    super(Condition.NONE, false);
  }
}
