package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207426 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 1 and 0 1 0 vertically.
 * @author Gregory Morse
 */
public class A207426 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207426() {
    super(1, Layout.ANTIDIAGONAL, 5, 6);
  }
}
