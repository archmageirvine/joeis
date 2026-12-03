package irvine.oeis.a207;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A207938 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 1 and 1 0 0 horizontally and 0 0 1 and 1 1 0 vertically.
 * @author Gregory Morse
 */
public class A207938 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A207938() {
    super(1, Layout.ANTIDIAGONAL, 18, 66);
  }
}
