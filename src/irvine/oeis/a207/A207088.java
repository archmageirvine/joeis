package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A207088 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 horizontally and 0 0 1 vertically.
 * @author Gregory Morse
 */
public class A207088 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207088() {
    super(1, Layout.ANTIDIAGONAL, 1, 2);
  }
}
