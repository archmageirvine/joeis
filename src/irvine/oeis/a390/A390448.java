package irvine.oeis.a390;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A390448
 * @author Gregory Morse
 */
public class A390448 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A390448() {
    super(false, p -> possible(p, 1));
  }
}
