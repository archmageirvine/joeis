package irvine.oeis.a325;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A325005 Array read by descending antidiagonals: A(n,k) is the number of unoriented colorings of the facets of a regular n-dimensional orthotope using up to k colors.
 * @author Gregory Morse
 */
public class A325005 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A325005() {
    super(1, 4, 1);
  }
}
