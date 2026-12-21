package irvine.oeis.a316;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A316843 Column 1 of table A316841.
 * @author Gregory Morse
 */
public class A316843 extends AffineSubsequence {

  /** Construct the sequence. */
  public A316843() {
    super(1, new A316841(), 3, -2);
  }
}
