package irvine.oeis.a107;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A107723 Column 0 of triangle A107722.
 * @author Gregory Morse
 */
public class A107723 extends TriangleSelector {

  /** Construct the sequence. */
  public A107723() {
    super(0, new A107722(), 0, n -> new int[] {n, 0});
  }
}
