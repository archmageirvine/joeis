package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A206883 T(n,k)=Number of nXk 0..1 arrays avoiding 0 1 0 horizontally and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A206883 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206883() {
    super(1, Layout.ANTIDIAGONAL, 4, 32);
  }
}
