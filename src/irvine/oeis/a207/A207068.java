package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207068 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 1 and 0 1 0 horizontally and 0 0 1 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207068 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207068() {
    super(1, Layout.ANTIDIAGONAL, 6, 34);
  }
}
