package irvine.oeis.a390;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A390365 Numbers whose prime indices are not the first sums minus 1 of any multiset beginning with 1. Sorted list of all Heinz numbers of non-rows of A390308. Sorted complement of A390309.
 * @author Gregory Morse
 */
public class A390365 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A390365() {
    super(false, p -> !increasing(p, 1, 1, false));
  }
}
