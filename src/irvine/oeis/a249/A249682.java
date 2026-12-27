package irvine.oeis.a249;

import irvine.oeis.a084.A084937;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A249682 A084937(3n).
 * @author Gregory Morse
 */
public class A249682 extends AffineSubsequence {

  /** Construct the sequence. */
  public A249682() {
    super(1, new A084937(), 3, 0);
  }
}
