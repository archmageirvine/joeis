package irvine.oeis.a345;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A345962 Numbers whose prime indices have alternating sum -2.
 * @author Gregory Morse
 */
public class A345962 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A345962() {
    super(false, p -> (p.length & 1) == 0 && alternating(p) == 2);
  }
}
