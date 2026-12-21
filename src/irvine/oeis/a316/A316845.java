package irvine.oeis.a316;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A316845 Column 3 of table A316841.
 * @author Gregory Morse
 */
public class A316845 extends AffineSubsequence {

  /** Construct the sequence. */
  public A316845() {
    super(1, new A316841(), 3, 0);
  }
}
