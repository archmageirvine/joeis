package irvine.oeis.a343;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A343643 Z-coordinate of points following the 3D square spiral defined in A343640.
 * @author Gregory Morse
 */
public class A343643 extends AffineSubsequence {

  /** Construct the sequence. */
  public A343643() {
    super(0, new A343640(), 3, 2);
  }
}
