package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152791 Column 0 of triangle A152790.
 * @author Gregory Morse
 */
public class A152791 extends TriangleSelector {

  /** Construct the sequence. */
  public A152791() {
    super(0, new A152790(), 0, n -> new int[] {n, 0});
  }
}
