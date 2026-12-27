package irvine.oeis.a249;

import irvine.oeis.a084.A084937;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A249680 A084937(3n+1).
 * @author Gregory Morse
 */
public class A249680 extends AffineSubsequence {

  /** Construct the sequence. */
  public A249680() {
    super(0, new A084937(), 3, 1);
  }
}
