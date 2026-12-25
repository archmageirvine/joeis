package irvine.oeis.a338;

import irvine.oeis.triangle.SignedFaceColoringTriangle;

/**
 * A338146 Triangle read by rows: T(n,k) is the number of oriented colorings of the edges of a regular n-D orthoplex (or ridges of a regular n-D orthotope) using exactly k colors. Row 1 has 1 column; row n&gt;1 has 2*n*(n-1) columns.
 * @author Gregory Morse
 */
public class A338146 extends SignedFaceColoringTriangle {
  /** Construct the sequence. */
  public A338146() {
    super(1, 0);
  }
}
