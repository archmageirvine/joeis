package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A208039 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A208039 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208039() {
    super(1, Layout.ANTIDIAGONAL, 5, 33);
  }
}
