package irvine.oeis.a208;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A208698 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 1 and 1 0 0 horizontally and 0 1 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A208698 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A208698() {
    super(1, Layout.ANTIDIAGONAL, 18, 36);
  }
}
