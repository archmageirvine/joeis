package irvine.oeis.a325;

import irvine.oeis.triangle.SignedFaceColoringTriangle;

/**
 * A325016 Triangle read by rows: T(n,k) is the number of oriented colorings of the facets of a regular n-dimensional orthoplex using exactly k colors. Row n has 2^n columns.
 * @author Gregory Morse
 */
public class A325016 extends SignedFaceColoringTriangle {
  /** Construct the sequence. */
  public A325016() {
    super(5, 0);
  }
}
