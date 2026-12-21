package irvine.oeis.a381;

import irvine.math.predicate.Predicates;

/**
 * A381634 Number of multisets that can be obtained by taking the sum of each block of a set multipartition (multiset of sets) of the prime indices of n with distinct block-sums.
 * @author Gregory Morse
 */
public class A381634 extends A381078 {

  /** Construct the sequence. */
  public A381634() {
    super(Predicates.SQUARE_FREE::is, false, Sums.DISTINCT, false);
  }
}
