package irvine.oeis.a102;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A102099 Column 1 of triangular matrix A102098, which shifts upward to exclude the main diagonal under matrix cube.
 * @author Gregory Morse
 */
public class A102099 extends PrependSequence {

  /** Construct the sequence. */
  public A102099() {
    super(0, new TriangleSelector(1, new A102098(), 0, n -> new int[] {n, 1}), 0);
  }
}
