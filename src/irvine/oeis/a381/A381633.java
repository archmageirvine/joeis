package irvine.oeis.a381;

import irvine.math.predicate.Predicates;

/**
 * A381633 Number of ways to partition the prime indices of n into sets with distinct sums.
 * @author Gregory Morse
 */
public class A381633 extends A381078 {

  /** Construct the sequence. */
  public A381633() {
    super(Predicates.SQUARE_FREE::is, false, Sums.DISTINCT, true);
  }
}
