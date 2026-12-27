package irvine.oeis.a139;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A139108 Bisection of A139102.
 * @author Gregory Morse
 */
public class A139108 extends AffineSubsequence {

  /** Construct the sequence. */
  public A139108() {
    super(1, new A139102(), 2, 0);
  }
}
