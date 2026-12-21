package irvine.oeis.a098;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A098541 Column 2 of triangle A098539, which shifts left one column under the matrix square.
 * @author Gregory Morse
 */
public class A098541 extends TriangleSelector {

  /** Construct the sequence. */
  public A098541() {
    super(0, new A098539(), 0, n -> new int[] {n + 2, 2});
  }
}
