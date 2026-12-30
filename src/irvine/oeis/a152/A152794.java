package irvine.oeis.a152;

import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A152794 Column 0 of matrix inverse of triangle A152790.
 * @author Gregory Morse
 */
public class A152794 extends TriangleSelector {

  /** Construct the sequence. */
  public A152794() {
    super(0, new Inverse(new A152790()), 0, n -> new int[] {n, 0});
  }
}
