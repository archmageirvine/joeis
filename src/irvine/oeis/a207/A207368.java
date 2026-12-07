package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207368 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 0 1 1 horizontally and 0 0 1 and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A207368 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207368() {
    super(1, Layout.ANTIDIAGONAL, 9, 10);
  }
}
