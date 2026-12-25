package irvine.oeis.a337;

import irvine.oeis.triangle.SimplexFaceColoringArray;

/**
 * A337885 Array read by descending antidiagonals: T(n,k) is the number of chiral pairs of colorings of the triangular faces of a regular n-dimensional simplex using k or fewer colors.
 * @author Gregory Morse
 */
public class A337885 extends SimplexFaceColoringArray {
  /** Construct the sequence. */
  public A337885() {
    super(2);
  }
}
