package irvine.oeis.a004;

import irvine.oeis.FiniteSequence;

/**
 * A004196 The numbers not expressible as the sum of 4 distinct nonzero squares can be written D*4^n union E. This is E.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A004196 extends FiniteSequence {

  /** Construct the sequence. */
  public A004196() {
    super(1, FINITE, A004195.exceptions(false));
  }
}
