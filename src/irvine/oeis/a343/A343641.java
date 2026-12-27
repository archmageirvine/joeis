package irvine.oeis.a343;

import irvine.oeis.transform.AffineSubsequence;

/**
 * A343641 X-coordinate of points following the 3D square spiral defined in A343640.
 * @author Gregory Morse
 */
public class A343641 extends AffineSubsequence {

  /** Construct the sequence. */
  public A343641() {
    super(0, new A343640(), 3, 0);
  }
}
