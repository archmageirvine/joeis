package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208287 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 0 0 1 horizontally and 0 0 1 and 1 1 0 vertically.
 * @author Gregory Morse
 */
public class A208287 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208287() {
    super(1, Layout.ANTIDIAGONAL, 3, 66);
  }
}
