package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;
import irvine.oeis.BinaryTripleGridSequence.Layout;

/**
 * A206889 T(n,k)=Number of nXk 0..1 arrays avoiding 0 1 0 horizontally and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A206889 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206889() {
    super(1, Layout.ANTIDIAGONAL, 4, 16);
  }
}
