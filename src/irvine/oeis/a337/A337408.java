package irvine.oeis.a337;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A337408 Array read by descending antidiagonals: T(n,k) is the number of unoriented colorings of the edges of a regular n-dimensional orthotope (hypercube) using k or fewer colors.
 * @author Gregory Morse
 */
public class A337408 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A337408() {
    super(1, 0, 1);
  }
}
