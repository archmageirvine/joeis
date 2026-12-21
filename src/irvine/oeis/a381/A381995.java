package irvine.oeis.a381;

import irvine.math.predicate.Predicates;

/**
 * A381995 Number of ways to partition the prime indices of n into constant blocks with a common sum.
 * @author Gregory Morse
 */
public class A381995 extends A381078 {

  /** Construct the sequence. */
  public A381995() {
    super(Predicates.PRIME_POWER::is, false, Sums.EQUAL, true);
  }
}
