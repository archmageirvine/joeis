package irvine.oeis.a179;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A179831 The (4*n+1)-st bit from the left in the binary expansion of A179757(4*n+1), i.e., a(n) = A179830(4*n+1).
 * @author Gregory Morse
 */
public class A179831 extends AffineSubsequence {

  /** Construct the sequence. */
  public A179831() {
    super(1, new A179830(), 4, 1);
  }
}
