package irvine.oeis.a123;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A123309 Column 3 of triangle A123305.
 * @author Gregory Morse
 */
public class A123309 extends TriangleSelector {

  /** Construct the sequence. */
  public A123309() {
    super(0, new A123305(), 0, n -> new int[] {n + 3, 3});
  }
}
