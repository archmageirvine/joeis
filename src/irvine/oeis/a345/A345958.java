package irvine.oeis.a345;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A345958 Numbers whose prime indices have reverse-alternating sum 1.
 * @author Gregory Morse
 */
public class A345958 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A345958() {
    super(false, p -> alternating(p) == 1);
  }
}
