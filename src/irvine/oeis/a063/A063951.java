package irvine.oeis.a063;

import irvine.oeis.FiniteSequence;

/**
 * A063951 Every number is the sum of 4 squares; these are the odd numbers n such that the first square can be taken to be any positive square &lt; n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A063951 extends FiniteSequence {

  /** Construct the sequence. */
  public A063951() {
    super(1, FINITE, A063950.terms(1, true));
  }
}
