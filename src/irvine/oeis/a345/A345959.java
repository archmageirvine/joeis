package irvine.oeis.a345;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A345959 Numbers whose prime indices have alternating sum -1.
 * @author Gregory Morse
 */
public class A345959 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A345959() {
    super(false, p -> (p.length & 1) == 0 && alternating(p) == 1);
  }
}
