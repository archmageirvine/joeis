package irvine.oeis.a118;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A118230 Column 3 of triangle A118229, starting with row 1 to include leading zeros.
 * @author Gregory Morse
 */
public class A118230 extends PrependSequence {

  /** Construct the sequence. */
  public A118230() {
    super(1, new TriangleSelector(3, new A118229(), 0, n -> new int[] {n - 1, 2}), 0, 0);
  }
}
