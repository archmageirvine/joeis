package irvine.oeis.a390;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A390364 Numbers whose prime indices are the first sums minus 1 of some multiset beginning with 1. Sorted list of all Heinz numbers of rows of A390308. Union of A390309.
 * @author Gregory Morse
 */
public class A390364 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A390364() {
    super(true, p -> increasing(p, 1, 1, false));
  }
}
