package irvine.oeis.a390;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A390364
 * @author Gregory Morse
 */
public class A390364 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A390364() {
    super(true, p -> increasing(p, 1, 1, false));
  }
}
