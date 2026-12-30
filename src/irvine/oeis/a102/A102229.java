package irvine.oeis.a102;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A102229 Column 1 of triangular matrix A102228, in which the first differences of row k forms row (k+1) of its matrix square-root (A102225).
 * @author Gregory Morse
 */
public class A102229 extends PrependSequence {

  /** Construct the sequence. */
  public A102229() {
    super(0, new TriangleSelector(1, new A102228(), 0, n -> new int[] {n, 1}), 0);
  }
}
