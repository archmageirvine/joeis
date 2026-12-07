package irvine.oeis.a123;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A123308 Column 2 of triangle A123305.
 * @author Gregory Morse
 */
public class A123308 extends TriangleSelector {

  /** Construct the sequence. */
  public A123308() {
    super(0, new A123305(), 0, n -> new int[] {n + 2, 2});
  }
}
