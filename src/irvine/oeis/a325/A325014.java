package irvine.oeis.a325;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A325014 Array read by descending antidiagonals: A(n,k) is the number of chiral pairs of colorings of the facets of a regular n-dimensional orthoplex using up to k colors.
 * @author Gregory Morse
 */
public class A325014 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A325014() {
    super(1, 5, 2);
  }
}
