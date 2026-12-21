package irvine.oeis.a370;

import irvine.oeis.PrimeFactorSubsets;

/**
 * A370586 Number of subsets of {1..n} containing n such that it is possible to choose a different prime factor of each element (choosable).
 * @author Gregory Morse
 */
public class A370586 extends PrimeFactorSubsets {

  /** Construct the sequence. */
  public A370586() {
    super(Condition.ANY, true);
  }
}
