package irvine.oeis.a381;

import irvine.math.predicate.Predicates;

/**
 * A381716 Number of multisets that can be obtained by taking the sum of each block of a multiset partition of the prime indices of n into constant blocks with distinct sums.
 * @author Gregory Morse
 */
public class A381716 extends A381078 {

  /** Construct the sequence. */
  public A381716() {
    super(Predicates.PRIME_POWER::is, false, Sums.DISTINCT, false);
  }
}
