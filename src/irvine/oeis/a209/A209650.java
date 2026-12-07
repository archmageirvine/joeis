package irvine.oeis.a209;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A209650 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 1 and 1 0 0 horizontally and 0 0 1 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A209650 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A209650() {
    super(1, Layout.ANTIDIAGONAL, 18, 34);
  }
}
