package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152797 Column 2 of triangle A152795.
 * @author Gregory Morse
 */
public class A152797 extends TriangleSelector {

  /** Construct the sequence. */
  public A152797() {
    super(0, new A152795(), 0, n -> new int[] {n + 2, 2});
  }
}
