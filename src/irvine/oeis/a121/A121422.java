package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121422 Column 1 of triangle A121420.
 * @author Gregory Morse
 */
public class A121422 extends TriangleSelector {

  /** Construct the sequence. */
  public A121422() {
    super(0, new A121420(), 0, n -> new int[] {n + 1, 1});
  }
}
