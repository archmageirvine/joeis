package irvine.oeis.a338;

import irvine.oeis.triangle.SimplexFaceColoringTriangle;

/**
 * A338113 Triangle read by rows: T(n,k) is the number of oriented colorings of the faces (and peaks) of a regular n-dimensional simplex using exactly k colors. Row n has C(n+1,3) columns.
 * @author Gregory Morse
 */
public class A338113 extends SimplexFaceColoringTriangle {
  /** Construct the sequence. */
  public A338113() {
    super(0);
  }
}
