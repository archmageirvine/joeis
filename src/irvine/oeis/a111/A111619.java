package irvine.oeis.a111;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A111619 Even-indexed bisection of the first lower diagonal (A111618).
 * @author Gregory Morse
 */
public class A111619 extends AffineSubsequence {

  /** Construct the sequence. */
  public A111619() {
    super(1, new A111618(), 2, 0);
  }
}
