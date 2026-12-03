package irvine.oeis.a109;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A109154 Column 1 of triangle A109152.
 * @author Gregory Morse
 */
public class A109154 extends TriangleSelector {

  /** Construct the sequence. */
  public A109154() {
    super(0, new A109152(), 0, n -> new int[] {n + 1, 1});
  }
}
