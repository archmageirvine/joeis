package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207752 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 1 and 0 1 1 horizontally and 0 0 1 and 1 0 0 vertically.
 * @author Gregory Morse
 */
public class A207752 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207752() {
    super(1, Layout.ANTIDIAGONAL, 10, 18);
  }
}
