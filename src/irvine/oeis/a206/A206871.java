package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A206871 T(n,k)=Number of nXk 0..1 arrays avoiding 0 0 0 horizontally and 1 0 1 vertically.
 * @author Gregory Morse
 */
public class A206871 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206871() {
    super(1, Layout.ANTIDIAGONAL, 1, 32);
  }
}
