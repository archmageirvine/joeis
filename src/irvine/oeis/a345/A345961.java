package irvine.oeis.a345;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A345961
 * @author Gregory Morse
 */
public class A345961 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A345961() {
    super(false, p -> alternating(p) == 2);
  }
}
