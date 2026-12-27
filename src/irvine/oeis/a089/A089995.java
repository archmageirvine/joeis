package irvine.oeis.a089;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a325.A325161;

/**
 * A089995 Products of pairs of distinct, non-consecutive primes.
 * @author Gregory Morse
 */
public class A089995 extends FilterSequence {

  /** Construct the sequence. */
  public A089995() {
    super(1, new A325161(), Predicates.SEMIPRIME::is);
  }
}
