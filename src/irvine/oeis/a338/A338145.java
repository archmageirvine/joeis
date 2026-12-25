package irvine.oeis.a338;

import irvine.oeis.triangle.SignedFaceColoringTriangle;

/**
 * A338145 Triangle read by rows: T(n,k) is the number of achiral colorings of the edges of a regular n-D orthotope (or ridges of a regular n-D orthoplex) using exactly k colors. Row n has n*2^(n-1) columns.
 * @author Gregory Morse
 */
public class A338145 extends SignedFaceColoringTriangle {
  /** Construct the sequence. */
  public A338145() {
    super(0, 3);
  }
}
