package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A208164 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 1 0 1 horizontally and 0 0 1 and 0 1 0 vertically.
 * @author Gregory Morse
 */
public class A208164 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208164() {
    super(1, Layout.ANTIDIAGONAL, 33, 6);
  }
}
