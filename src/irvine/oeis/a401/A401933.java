package irvine.oeis.a401;

import irvine.oeis.a304.A304526;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A401933 Trisection of M\u00f6bius transform of A064664, where A064664 is the inverse permutation of EKG-sequence: a(n) = A304526(3*n).
 * @author Gregory Morse
 */
public class A401933 extends AffineSubsequence {

  /** Construct the sequence. */
  public A401933() {
    super(1, new A304526(), 3, 0);
  }
}
