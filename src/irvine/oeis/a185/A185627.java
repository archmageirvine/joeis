package irvine.oeis.a185;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A185627 Column 2 of triangle A185624.
 * @author Gregory Morse
 */
public class A185627 extends TriangleSelector {

  /** Construct the sequence. */
  public A185627() {
    super(0, new A185624(), 0, n -> new int[] {n + 2, 2});
  }
}
