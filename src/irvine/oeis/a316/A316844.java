package irvine.oeis.a316;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A316844 Column 2 of table A316841.
 * @author Gregory Morse
 */
public class A316844 extends AffineSubsequence {

  /** Construct the sequence. */
  public A316844() {
    super(1, new A316841(), 3, -1);
  }
}
