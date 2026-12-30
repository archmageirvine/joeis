package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152792 Column 1 of triangle A152790.
 * @author Gregory Morse
 */
public class A152792 extends TriangleSelector {

  /** Construct the sequence. */
  public A152792() {
    super(0, new A152790(), 0, n -> new int[] {n + 1, 1});
  }
}
