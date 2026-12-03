package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207123 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 1 and 0 1 0 horizontally and 0 0 1 and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A207123 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207123() {
    super(1, Layout.ANTIDIAGONAL, 6, 10);
  }
}
