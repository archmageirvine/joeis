package irvine.oeis.a224;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A224802 Column 2 of triangle A224798.
 * @author Gregory Morse
 */
public class A224802 extends TriangleSelector {

  /** Construct the sequence. */
  public A224802() {
    super(0, new A224798(), 0, n -> new int[] {n + 2, 2});
  }
}
