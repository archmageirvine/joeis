package irvine.oeis.a337;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A337891 Array read by descending antidiagonals: T(n,k) is the number of oriented colorings of the faces of a regular n-dimensional orthoplex (cross polytope) using k or fewer colors.
 * @author Gregory Morse
 */
public class A337891 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A337891() {
    super(2, 3, 0);
  }
}
