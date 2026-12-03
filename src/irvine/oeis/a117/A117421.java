package irvine.oeis.a117;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A117421 Column 3 of triangle A117418.
 * @author Gregory Morse
 */
public class A117421 extends TriangleSelector {

  /** Construct the sequence. */
  public A117421() {
    super(0, new A117418(), 0, n -> new int[] {n + 3, 3});
  }
}
