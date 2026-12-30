package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135904 Column 1 of triangle A135902.
 * @author Gregory Morse
 */
public class A135904 extends TriangleSelector {

  /** Construct the sequence. */
  public A135904() {
    super(0, new A135902(), 0, n -> new int[] {n + 1, 1});
  }
}
