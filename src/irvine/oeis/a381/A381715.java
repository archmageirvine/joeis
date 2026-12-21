package irvine.oeis.a381;

import irvine.math.predicate.Predicates;

/**
 * A381715 Number of multisets that can be obtained by taking the sum of each block of a multiset partition of the prime indices of n into distinct constant blocks.
 * @author Gregory Morse
 */
public class A381715 extends A381078 {

  /** Construct the sequence. */
  public A381715() {
    super(Predicates.PRIME_POWER::is, true, Sums.ANY, false);
  }
}
