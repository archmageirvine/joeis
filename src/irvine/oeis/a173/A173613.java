package irvine.oeis.a173;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A173613 Even bisection of A173610.
 * @author Gregory Morse
 */
public class A173613 extends AffineSubsequence {

  /** Construct the sequence. */
  public A173613() {
    super(0, new A173610(), 2, 0);
  }
}
