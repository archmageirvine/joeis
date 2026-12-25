package irvine.oeis.a337;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A337414 Array read by descending antidiagonals: T(n,k) is the number of achiral colorings of the edges of a regular n-dimensional orthoplex (cross polytope) using k or fewer colors.
 * @author Gregory Morse
 */
public class A337414 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A337414() {
    super(1, 1, 3);
  }
}
