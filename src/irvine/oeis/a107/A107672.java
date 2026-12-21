package irvine.oeis.a107;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A107672 Column 0 of triangle A107671.
 * @author Gregory Morse
 */
public class A107672 extends TriangleSelector {

  /** Construct the sequence. */
  public A107672() {
    super(0, new A107671(), 0, n -> new int[] {n, 0});
  }
}
