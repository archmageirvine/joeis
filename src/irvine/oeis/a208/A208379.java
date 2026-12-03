package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208379 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 1 1 1 horizontally and 0 0 1 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A208379 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208379() {
    super(1, Layout.ANTIDIAGONAL, 129, 34);
  }
}
