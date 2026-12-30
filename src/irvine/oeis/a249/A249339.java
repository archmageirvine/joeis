package irvine.oeis.a249;

import irvine.oeis.FilterPositionSequence;

/**
 * A249339 Positions of ones in A249336; positions of zeros in A249338.
 * @author Gregory Morse
 */
public class A249339 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A249339() {
    super(1, 1, new A249336(), 1);
  }
}
