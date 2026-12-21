package irvine.oeis.a316;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A316846 Column 1 of table A316842.
 * @author Gregory Morse
 */
public class A316846 extends AffineSubsequence {

  /** Construct the sequence. */
  public A316846() {
    super(1, new A316842(), 3, -2);
  }
}
