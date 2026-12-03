package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207254 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 1 and 1 0 1 horizontally and 0 1 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207254 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207254() {
    super(1, Layout.ANTIDIAGONAL, 34, 36);
  }
}
