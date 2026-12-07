package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208780 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 0 0 1 horizontally and 0 1 1 and 1 1 1 vertically.
 * @author Gregory Morse
 */
public class A208780 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208780() {
    super(1, Layout.ANTIDIAGONAL, 3, 136);
  }
}
