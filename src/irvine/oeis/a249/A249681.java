package irvine.oeis.a249;

import irvine.oeis.a084.A084937;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A249681 A084937(3n+2).
 * @author Gregory Morse
 */
public class A249681 extends AffineSubsequence {

  /** Construct the sequence. */
  public A249681() {
    super(0, new A084937(), 3, 2);
  }
}
