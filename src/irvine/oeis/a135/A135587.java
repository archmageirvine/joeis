package irvine.oeis.a135;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A135587 a(n) = A135586(2n).
 * @author Gregory Morse
 */
public class A135587 extends AffineSubsequence {

  /** Construct the sequence. */
  public A135587() {
    super(1, new A135586(), 2, 0);
  }
}
