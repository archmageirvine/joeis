package irvine.oeis.a224;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A224800 Column 0 of triangle A224798.
 * @author Gregory Morse
 */
public class A224800 extends TriangleSelector {

  /** Construct the sequence. */
  public A224800() {
    super(0, new A224798(), 0, n -> new int[] {n, 0});
  }
}
