package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135903 Column 0 of triangle A135902; also equals column 2 of triangle A135902 (shift right).
 * @author Gregory Morse
 */
public class A135903 extends TriangleSelector {

  /** Construct the sequence. */
  public A135903() {
    super(0, new A135902(), 0, n -> new int[] {n, 0});
  }
}
