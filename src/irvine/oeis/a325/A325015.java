package irvine.oeis.a325;

import irvine.oeis.triangle.SignedFaceColoringArray;

/**
 * A325015 Array read by descending antidiagonals: T(n,k) is the number of achiral colorings of the facets of a regular n-dimensional orthoplex using up to k colors.
 * @author Gregory Morse
 */
public class A325015 extends SignedFaceColoringArray {
  /** Construct the sequence. */
  public A325015() {
    super(1, 5, 3);
  }
}
