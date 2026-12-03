package irvine.oeis.a123;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A123306 Column 0 of triangle A123305.
 * @author Gregory Morse
 */
public class A123306 extends TriangleSelector {

  /** Construct the sequence. */
  public A123306() {
    super(0, new A123305(), 0, n -> new int[] {n, 0});
  }
}
