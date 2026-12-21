package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A102918 Column 1 of triangle A102916.
 * @author Gregory Morse
 */
public class A102918 extends PrependSequence {

  /** Construct the sequence. */
  public A102918() {
    super(0, new TriangleSelector(1, new A102916(), 0, n -> new int[] {n, 1}), Z.ZERO);
  }
}
