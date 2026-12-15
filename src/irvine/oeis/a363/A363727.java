package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363727
 * @author Gregory Morse
 */
public class A363727 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363727() {
    super(false, p -> 2L * mode(p) == median2(p) && (long) mode(p) * p.length == sum(p));
  }
}
