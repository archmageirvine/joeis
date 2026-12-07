package irvine.oeis.a347;

import irvine.oeis.FilterPositionSequence;

/**
 * A347314 Fixed points of A347113.
 * @author Gregory Morse
 */
public class A347314 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A347314() {
    super(1, 1, new A347113(), FIXED_POINT);
  }
}
