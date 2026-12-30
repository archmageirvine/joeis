package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A117336 Column 1 of triangle A117335.
 * @author Gregory Morse
 */
public class A117336 extends PrependSequence {

  /** Construct the sequence. */
  public A117336() {
    super(0, new TriangleSelector(1, new A117335(), 0, n -> new int[] {n, 1}), Z.ZERO);
  }
}
