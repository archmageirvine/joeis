package irvine.oeis.a381;

import irvine.math.predicate.Predicates;

/**
 * A381441 Number of multisets that can be obtained by partitioning the prime indices of n into a set of sets (set system) and taking their sums.
 * @author Gregory Morse
 */
public class A381441 extends A381078 {

  /** Construct the sequence. */
  public A381441() {
    super(Predicates.SQUARE_FREE::is, true, Sums.ANY, false);
  }
}
