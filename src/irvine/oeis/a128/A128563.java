package irvine.oeis.a128;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A128563 Column 2 of triangle A128562.
 * @author Gregory Morse
 */
public class A128563 extends TriangleSelector {

  /** Construct the sequence. */
  public A128563() {
    super(0, new A128562(), 0, n -> new int[] {n + 2, 2});
  }
}
