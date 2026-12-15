package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363730
 * @author Gregory Morse
 */
public class A363730 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363730() {
    super(false, p -> 2L * mode(p) != median2(p) && (long) mode(p) * p.length != sum(p) && median2(p) * p.length != 2 * sum(p));
  }
}
