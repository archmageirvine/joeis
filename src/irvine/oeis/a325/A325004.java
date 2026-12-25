package irvine.oeis.a325;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A325004 Array read by descending antidiagonals: A(n,k) is the number of oriented colorings of the facets of a regular n-dimensional orthotope using up to k colors.
 * @author Gregory Morse
 */
public class A325004 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A325004() {
    super(1, 4, 0);
  }
}
