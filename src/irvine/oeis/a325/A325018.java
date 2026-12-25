package irvine.oeis.a325;

import irvine.oeis.triangle.SignedFaceColoringTriangle;

/**
 * A325018 Triangle read by rows: T(n,k) is the number of chiral pairs of colorings of the facets of a regular n-dimensional orthoplex using exactly k colors. Row n has 2^n columns.
 * @author Gregory Morse
 */
public class A325018 extends SignedFaceColoringTriangle {
  /** Construct the sequence. */
  public A325018() {
    super(5, 2);
  }
}
