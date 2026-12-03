package irvine.oeis.a117;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A117424 Column 6 of triangle A117418.
 * @author Gregory Morse
 */
public class A117424 extends TriangleSelector {

  /** Construct the sequence. */
  public A117424() {
    super(0, new A117418(), 0, n -> new int[] {n + 6, 6});
  }
}
