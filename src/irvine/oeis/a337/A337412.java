package irvine.oeis.a337;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A337412 Array read by descending antidiagonals: T(n,k) is the number of unoriented colorings of the edges of a regular n-dimensional orthoplex (cross polytope) using k or fewer colors.
 * @author Gregory Morse
 */
public class A337412 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A337412() {
    super(1, 1, 1);
  }
}
