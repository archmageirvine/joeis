package irvine.oeis.a112;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A112048 Bisection of A112046.
 * @author Gregory Morse
 */
public class A112048 extends AffineSubsequence {

  /** Construct the sequence. */
  public A112048() {
    super(1, new A112046(), 2, 0);
  }
}
