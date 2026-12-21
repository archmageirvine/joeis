package irvine.oeis.a107;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A107725 Column 0 of A107724, which is the matrix logarithm of triangle A107719.
 * @author Gregory Morse
 */
public class A107725 extends TriangleSelector {

  /** Construct the sequence. */
  public A107725() {
    super(0, new A107724(), 0, n -> new int[] {n, 0});
  }
}
