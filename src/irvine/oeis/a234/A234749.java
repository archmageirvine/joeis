package irvine.oeis.a234;

import irvine.oeis.FilterPositionSequence;

/**
 * A234749 Fixed points of permutation A234746.
 * @author Gregory Morse
 */
public class A234749 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A234749() {
    super(1, 1, new A234746(), FIXED_POINT);
  }
}
