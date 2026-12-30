package irvine.oeis.a055;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A055564 Bisection of A055878.
 * @author Gregory Morse
 */
public class A055564 extends AffineSubsequence {

  /** Construct the sequence. */
  public A055564() {
    super(1, new A055878(), 2, -1);
  }
}
