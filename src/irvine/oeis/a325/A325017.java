package irvine.oeis.a325;

import irvine.oeis.triangle.SignedFaceColoringTriangle;

/**
 * A325017 Triangle read by rows: T(n,k) is the number of unoriented colorings of the facets of a regular n-dimensional orthoplex using exactly k colors. Row n has 2^n columns.
 * @author Gregory Morse
 */
public class A325017 extends SignedFaceColoringTriangle {
  /** Construct the sequence. */
  public A325017() {
    super(5, 1);
  }
}
