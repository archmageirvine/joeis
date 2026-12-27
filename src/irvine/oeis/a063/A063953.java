package irvine.oeis.a063;

import irvine.oeis.FiniteSequence;

/**
 * A063953 Of course every number is the sum of 4 squares; these are the numbers not of the form 4m+2 such that the first square can be taken to be any square &lt; n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A063953 extends FiniteSequence {

  /** Construct the sequence. */
  public A063953() {
    super(0, FINITE, A063950.terms(0, false));
  }
}
