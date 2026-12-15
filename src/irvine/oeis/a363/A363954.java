package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363954
 * @author Gregory Morse
 */
public class A363954 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363954() {
    super(false, p -> sum(p) / p.length == 2);
  }
}
