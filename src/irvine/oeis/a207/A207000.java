package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A207000 T(n,k)=Number of nXk 0..1 arrays avoiding 0 1 0 horizontally and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A207000 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207000() {
    super(1, Layout.ANTIDIAGONAL, 4, 8);
  }
}
