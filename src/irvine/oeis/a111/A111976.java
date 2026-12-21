package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111976 Column 0 of triangle A111975, which shifts columns left and up under matrix square.
 * @author Gregory Morse
 */
public class A111976 extends TriangleSelector {

  /** Construct the sequence. */
  public A111976() {
    super(0, new A111975(), 0, n -> new int[] {n, 0});
  }
}
