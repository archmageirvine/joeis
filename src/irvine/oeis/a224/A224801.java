package irvine.oeis.a224;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A224801 Column 1 of triangle A224798.
 * @author Gregory Morse
 */
public class A224801 extends TriangleSelector {

  /** Construct the sequence. */
  public A224801() {
    super(0, new A224798(), 0, n -> new int[] {n + 1, 1});
  }
}
