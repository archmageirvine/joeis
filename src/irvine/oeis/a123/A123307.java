package irvine.oeis.a123;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A123307 Column 1 of triangle A123305.
 * @author Gregory Morse
 */
public class A123307 extends TriangleSelector {

  /** Construct the sequence. */
  public A123307() {
    super(0, new A123305(), 0, n -> new int[] {n + 1, 1});
  }
}
