package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A206994 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 horizontally and 1 1 1 vertically.
 * @author Gregory Morse
 */
public class A206994 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206994() {
    super(1, Layout.ANTIDIAGONAL, 1, 128);
  }
}
