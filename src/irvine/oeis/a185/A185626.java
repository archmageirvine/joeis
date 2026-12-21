package irvine.oeis.a185;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A185626 Column 1 of triangle A185624.
 * @author Gregory Morse
 */
public class A185626 extends TriangleSelector {

  /** Construct the sequence. */
  public A185626() {
    super(0, new A185624(), 0, n -> new int[] {n + 1, 1});
  }
}
