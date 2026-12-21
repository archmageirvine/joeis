package irvine.oeis.a381;

import irvine.math.predicate.Predicates;

/**
 * A381455 Number of multisets that can be obtained by taking the sum of each block of a multiset partition of the prime indices of n into a multiset of constant multisets.
 * @author Gregory Morse
 */
public class A381455 extends A381078 {

  /** Construct the sequence. */
  public A381455() {
    super(Predicates.PRIME_POWER::is, false, Sums.ANY, false);
  }
}
