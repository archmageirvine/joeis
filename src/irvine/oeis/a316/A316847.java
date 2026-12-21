package irvine.oeis.a316;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A316847 Column 2 of table A316842.
 * @author Gregory Morse
 */
public class A316847 extends AffineSubsequence {

  /** Construct the sequence. */
  public A316847() {
    super(1, new A316842(), 3, -1);
  }
}
