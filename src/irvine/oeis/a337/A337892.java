package irvine.oeis.a337;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A337892 Array read by descending antidiagonals: T(n,k) is the number of unoriented colorings of the faces of a regular n-dimensional orthoplex (cross polytope) using k or fewer colors.
 * @author Gregory Morse
 */
public class A337892 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A337892() {
    super(2, 3, 1);
  }
}
