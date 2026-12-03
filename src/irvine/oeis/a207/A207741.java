package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207741 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 and 0 1 0 horizontally and 0 0 1 and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A207741 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207741() {
    super(1, Layout.ANTIDIAGONAL, 5, 18);
  }
}
