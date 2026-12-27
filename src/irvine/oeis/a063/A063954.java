package irvine.oeis.a063;

import irvine.oeis.FiniteSequence;

/**
 * A063954 Every number is the sum of 4 squares; these are the odd numbers such that the first square can be taken to be any square &lt; n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A063954 extends FiniteSequence {

  /** Construct the sequence. */
  public A063954() {
    super(1, FINITE, A063950.terms(0, true));
  }
}
