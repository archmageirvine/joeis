package irvine.oeis.a118;

import irvine.oeis.PrependSequence;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A118234 Column 3 of triangle A118233, starting at row 1 to include leading zeros.
 * @author Gregory Morse
 */
public class A118234 extends PrependSequence {

  /** Construct the sequence. */
  public A118234() {
    super(1, new TriangleSelector(3, new A118233(), 1, n -> new int[] {n, 3}), 0, 0);
  }
}
