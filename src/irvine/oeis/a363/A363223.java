package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363223 Numbers with bigomega equal to median prime index.
 * @author Gregory Morse
 */
public class A363223 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363223() {
    super(false, p -> 2L * p.length == median2(p));
  }
}
