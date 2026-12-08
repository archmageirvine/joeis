package irvine.oeis.a112;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A112047 Bisection of A112046.
 * @author Gregory Morse
 */
public class A112047 extends AffineSubsequence {

  /** Construct the sequence. */
  public A112047() {
    super(1, new A112046(), 2, -1);
  }
}
