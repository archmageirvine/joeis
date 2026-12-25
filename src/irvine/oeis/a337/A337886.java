package irvine.oeis.a337;

import irvine.oeis.triangle.SimplexFaceColoringArray;

/**
 * A337886 Array read by descending antidiagonals: T(n,k) is the number of achiral colorings of the triangular faces of a regular n-dimensional simplex using k or fewer colors.
 * @author Gregory Morse
 */
public class A337886 extends SimplexFaceColoringArray {
  /** Construct the sequence. */
  public A337886() {
    super(3);
  }
}
