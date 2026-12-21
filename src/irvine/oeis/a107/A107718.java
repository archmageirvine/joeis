package irvine.oeis.a107;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A107718 Column 1 of triangle A107717.
 * @author Gregory Morse
 */
public class A107718 extends TriangleSelector {

  /** Construct the sequence. */
  public A107718() {
    super(0, new A107717(), 0, n -> new int[] {n + 1, 1});
  }
}
