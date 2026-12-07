package irvine.oeis.a177;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A177393 Column 2 of triangle A177390.
 * @author Gregory Morse
 */
public class A177393 extends TriangleSelector {

  /** Construct the sequence. */
  public A177393() {
    super(0, new A177390(), 0, n -> new int[] {n + 2, 2});
  }
}
