package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208108 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 1 1 and 1 1 0 vertically.
 * @author Gregory Morse
 */
public class A208108 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208108() {
    super(1, Layout.ANTIDIAGONAL, 5, 72);
  }
}
