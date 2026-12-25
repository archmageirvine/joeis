package irvine.oeis.a325;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A325013 Array read by descending antidiagonals: A(n,k) is the number of unoriented colorings of the facets of a regular n-dimensional orthoplex using up to k colors.
 * @author Gregory Morse
 */
public class A325013 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A325013() {
    super(1, 5, 1);
  }
}
