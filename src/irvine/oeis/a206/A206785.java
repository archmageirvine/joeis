package irvine.oeis.a206;

import irvine.oeis.BinaryTripleGridSequence;

/**
 * A206785 T(n,k) = Number of n X k 0..1 arrays avoiding 0 0 1 horizontally and 0 1 1 vertically.
 * @author Gregory Morse
 */
public class A206785 extends BinaryTripleGridSequence {

  /** Construct the sequence. */
  public A206785() {
    super(1, Layout.ANTIDIAGONAL, 2, 8);
  }
}
