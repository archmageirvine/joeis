package irvine.oeis.a384;

import irvine.oeis.PrimeIndexRefinements;

/**
 * A384179 Number of ways to choose strict integer partitions of each conjugate prime index of n.
 * @author Gregory Morse
 */
public class A384179 extends PrimeIndexRefinements {

  /** Construct the sequence. */
  public A384179() {
    super(true, A384179::independent);
  }
}
