package irvine.oeis.a139;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A139107 Bisection of A139102.
 * @author Gregory Morse
 */
public class A139107 extends AffineSubsequence {

  /** Construct the sequence. */
  public A139107() {
    super(1, new A139102(), 2, -1);
  }
}
