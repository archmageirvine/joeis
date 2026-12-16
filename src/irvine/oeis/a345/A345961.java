package irvine.oeis.a345;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A345961 Numbers whose prime indices have reverse-alternating sum 2.
 * @author Gregory Morse
 */
public class A345961 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A345961() {
    super(false, p -> alternating(p) == 2);
  }
}
