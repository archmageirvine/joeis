package irvine.oeis.a390;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A390365
 * @author Gregory Morse
 */
public class A390365 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A390365() {
    super(false, p -> !increasing(p, 1, 1, false));
  }
}
