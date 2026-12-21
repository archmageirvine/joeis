package irvine.oeis.a102;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A102087 Column 1 of triangular matrix A102086, which shifts upward to exclude the main diagonal under matrix square.
 * @author Gregory Morse
 */
public class A102087 extends PrependSequence {

  /** Construct the sequence. */
  public A102087() {
    super(0, new TriangleSelector(1, new A102086(), 0, n -> new int[] {n, 1}), 0);
  }
}
