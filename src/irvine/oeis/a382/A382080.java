package irvine.oeis.a382;

import irvine.math.predicate.Predicates;
import irvine.oeis.a381.A381078;

/**
 * A382080 Number of ways to partition the prime indices of n into sets with a common sum.
 * @author Gregory Morse
 */
public class A382080 extends A381078 {

  /** Construct the sequence. */
  public A382080() {
    super(Predicates.SQUARE_FREE::is, false, Sums.EQUAL, true);
  }
}
