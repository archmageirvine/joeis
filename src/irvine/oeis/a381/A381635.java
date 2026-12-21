package irvine.oeis.a381;

import irvine.math.predicate.Predicates;

/**
 * A381635 Number of ways to partition the prime indices of n into constant blocks with distinct sums.
 * @author Gregory Morse
 */
public class A381635 extends A381078 {

  /** Construct the sequence. */
  public A381635() {
    super(Predicates.PRIME_POWER::is, false, Sums.DISTINCT, true);
  }
}
