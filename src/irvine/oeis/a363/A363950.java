package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363950 Numbers whose prime indices have rounded-up mean 2.
 * @author Gregory Morse
 */
public class A363950 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363950() {
    super(false, p -> sum(p) > p.length && sum(p) <= 2L * p.length);
  }
}
