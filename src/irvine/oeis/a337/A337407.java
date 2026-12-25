package irvine.oeis.a337;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A337407 Array read by descending antidiagonals: T(n,k) is the number of oriented colorings of the edges of a regular n-dimensional orthotope (hypercube) using k or fewer colors.
 * @author Gregory Morse
 */
public class A337407 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A337407() {
    super(1, 0, 0);
  }
}
