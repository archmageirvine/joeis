package irvine.oeis.a117;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A117422 Column 4 of triangle A117418.
 * @author Gregory Morse
 */
public class A117422 extends TriangleSelector {

  /** Construct the sequence. */
  public A117422() {
    super(0, new A117418(), 0, n -> new int[] {n + 4, 4});
  }
}
