package irvine.oeis.a117;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A117420 Column 2 of triangle A117418.
 * @author Gregory Morse
 */
public class A117420 extends TriangleSelector {

  /** Construct the sequence. */
  public A117420() {
    super(0, new A117418(), 0, n -> new int[] {n + 2, 2});
  }
}
