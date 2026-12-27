package irvine.oeis.a374;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A374430 Odd bisection of A374431.
 * @author Gregory Morse
 */
public class A374430 extends AffineSubsequence {

  /** Construct the sequence. */
  public A374430() {
    super(0, new A374431(), 2, 1);
  }
}
