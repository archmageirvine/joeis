package irvine.oeis.a343;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A343633 Z-coordinate of the points following the 3D spiral defined in A343630.
 * @author Gregory Morse
 */
public class A343633 extends AffineSubsequence {

  /** Construct the sequence. */
  public A343633() {
    super(0, new A343630(), 3, 2);
  }
}
