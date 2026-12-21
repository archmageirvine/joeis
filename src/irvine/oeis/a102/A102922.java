package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A102922 Column 1 of triangle A102920, which equals the matrix square of A102098.
 * @author Gregory Morse
 */
public class A102922 extends PrependSequence {

  /** Construct the sequence. */
  public A102922() {
    super(0, new TriangleSelector(1, new A102920(), 0, n -> new int[] {n, 1}), Z.ZERO);
  }
}
