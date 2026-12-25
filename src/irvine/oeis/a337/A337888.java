package irvine.oeis.a337;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A337888 Array read by descending antidiagonals: T(n,k) is the number of unoriented colorings of the square faces of a regular n-dimensional orthotope (hypercube) using k or fewer colors.
 * @author Gregory Morse
 */
public class A337888 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A337888() {
    super(2, 2, 1);
  }
}
