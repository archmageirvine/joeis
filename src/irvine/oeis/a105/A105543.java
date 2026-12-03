package irvine.oeis.a105;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A105543 Column 0 of triangle A105542, which equals the matrix square of triangle A105540.
 * @author Gregory Morse
 */
public class A105543 extends TriangleSelector {

  /** Construct the sequence. */
  public A105543() {
    super(0, new A105542(), 0, n -> new int[] {n, 0});
  }
}
