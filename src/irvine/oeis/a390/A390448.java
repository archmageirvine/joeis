package irvine.oeis.a390;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A390448 Numbers whose prime indices are the first sums of some weakly increasing sequence of positive integers.
 * @author Gregory Morse
 */
public class A390448 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A390448() {
    super(false, p -> possible(p, 1));
  }
}
