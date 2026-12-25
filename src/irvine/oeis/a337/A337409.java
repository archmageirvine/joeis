package irvine.oeis.a337;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A337409 Array read by descending antidiagonals: T(n,k) is the number of chiral pairs of colorings of the edges of a regular n-dimensional orthotope (hypercube) using k or fewer colors.
 * @author Gregory Morse
 */
public class A337409 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A337409() {
    super(1, 0, 2);
  }
}
