package irvine.oeis.a338;

import irvine.oeis.triangle.SignedFaceColoringTriangle;

/**
 * A338143 Triangle read by rows: T(n,k) is the number of unoriented colorings of the edges of a regular n-D orthotope (or ridges of a regular n-D orthoplex) using exactly k colors. Row n has n*2^(n-1) columns.
 * @author Gregory Morse
 */
public class A338143 extends SignedFaceColoringTriangle {
  /** Construct the sequence. */
  public A338143() {
    super(0, 1);
  }
}
