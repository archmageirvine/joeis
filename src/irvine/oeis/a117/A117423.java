package irvine.oeis.a117;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A117423 Column 5 of triangle A117418.
 * @author Gregory Morse
 */
public class A117423 extends TriangleSelector {

  /** Construct the sequence. */
  public A117423() {
    super(0, new A117418(), 0, n -> new int[] {n + 5, 5});
  }
}
