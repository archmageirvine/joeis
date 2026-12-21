package irvine.oeis.a361;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A361867 Positive integers &gt; 1 whose prime indices satisfy (maximum) &gt; 2*(median).
 * @author Gregory Morse
 */
public class A361867 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A361867() {
    super(false, p -> p[0] > median2(p));
  }
}
