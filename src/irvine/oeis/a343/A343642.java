package irvine.oeis.a343;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A343642 Y-coordinate of points following the 3D square spiral defined in A343640.
 * @author Gregory Morse
 */
public class A343642 extends AffineSubsequence {

  /** Construct the sequence. */
  public A343642() {
    super(0, new A343640(), 3, 1);
  }
}
