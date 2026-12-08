package irvine.oeis.a209;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A209224 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 1 0 and 1 1 1 vertically.
 * @author Gregory Morse
 */
public class A209224 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A209224() {
    super(1, Layout.ANTIDIAGONAL, 5, 132);
  }
}
