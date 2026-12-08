package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A207442 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 1 and 0 1 0 horizontally and 0 0 1 and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A207442 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207442() {
    super(1, Layout.ANTIDIAGONAL, 6, 18);
  }
}
