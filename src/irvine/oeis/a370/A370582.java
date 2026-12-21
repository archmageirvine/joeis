package irvine.oeis.a370;

import irvine.oeis.PrimeFactorSubsets;

/**
 * A370582 Number of subsets of {1..n} such that it is possible to choose a different prime factor of each element.
 * @author Gregory Morse
 */
public class A370582 extends PrimeFactorSubsets {

  /** Construct the sequence. */
  public A370582() {
    super(Condition.ANY, false);
  }
}
