package irvine.oeis.a316;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A316848 Column 3 of table A316842.
 * @author Gregory Morse
 */
public class A316848 extends AffineSubsequence {

  /** Construct the sequence. */
  public A316848() {
    super(1, new A316842(), 3, 0);
  }
}
