package irvine.oeis.a361;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A361856 Positive integers whose prime indices satisfy (maximum) = 2*(median).
 * @author Gregory Morse
 */
public class A361856 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A361856() {
    super(false, p -> p[0] == median2(p));
  }
}
