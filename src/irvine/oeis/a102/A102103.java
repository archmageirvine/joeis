package irvine.oeis.a102;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A102103 Column 1 of triangular matrix A102101, which shifts upward to exclude the main diagonal under matrix fourth power.
 * @author Gregory Morse
 */
public class A102103 extends PrependSequence {

  /** Construct the sequence. */
  public A102103() {
    super(0, new TriangleSelector(1, new A102101(), 0, n -> new int[] {n, 1}), 0);
  }
}
