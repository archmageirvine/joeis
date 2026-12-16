package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363222 Numbers whose multiset of prime indices satisfies (maximum) - (minimum) = (length).
 * @author Gregory Morse
 */
public class A363222 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363222() {
    super(false, p -> p.length == p[0] - p[p.length - 1]);
  }
}
