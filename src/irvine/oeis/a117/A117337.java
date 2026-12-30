package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A117337 Column 2 of triangle A117335.
 * @author Gregory Morse
 */
public class A117337 extends PrependSequence {

  /** Construct the sequence. */
  public A117337() {
    super(0, new TriangleSelector(2, new A117335(), 0, n -> new int[] {n, 2}), Z.ZERO, Z.ZERO);
  }
}
