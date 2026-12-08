package irvine.oeis.a350;

import irvine.oeis.FilterSequence;

/**
 * A350617 Odd-valued terms in A350877.
 * @author Gregory Morse
 */
public class A350617 extends FilterSequence {

  /** Construct the sequence. */
  public A350617() {
    super(1, new A350877(), ODD);
  }
}
