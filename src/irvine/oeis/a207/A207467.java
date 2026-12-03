package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207467 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 0 1 1 horizontally and 0 1 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207467 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207467() {
    super(1, Layout.ANTIDIAGONAL, 9, 36);
  }
}
