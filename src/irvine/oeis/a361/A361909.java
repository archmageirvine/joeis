package irvine.oeis.a361;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A361909 Positive integers &gt; 1 whose prime indices satisfy: (maximum) = 2*(length).
 * @author Gregory Morse
 */
public class A361909 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A361909() {
    super(false, p -> p[0] == 2 * p.length);
  }
}
