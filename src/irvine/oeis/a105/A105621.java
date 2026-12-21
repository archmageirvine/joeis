package irvine.oeis.a105;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A105621 Column 2 of triangle A105620.
 * @author Gregory Morse
 */
public class A105621 extends TriangleSelector {

  /** Construct the sequence. */
  public A105621() {
    super(0, new A105620(), 0, n -> new int[] {n + 2, 2});
  }
}
