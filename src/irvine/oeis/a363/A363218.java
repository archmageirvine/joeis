package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363218
 * @author Gregory Morse
 */
public class A363218 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363218() {
    super(false, p -> p.length == 2L * p[0]);
  }
}
