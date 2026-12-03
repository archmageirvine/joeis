package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207949 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 1 and 0 1 1 horizontally and 0 1 0 and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A207949 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207949() {
    super(1, Layout.ANTIDIAGONAL, 10, 36);
  }
}
