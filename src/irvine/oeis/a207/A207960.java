package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A207960 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 1 0 1 horizontally and 0 0 1 and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A207960 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207960() {
    super(1, Layout.ANTIDIAGONAL, 33, 18);
  }
}
