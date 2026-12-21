package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111819 Column 0 of the matrix logarithm (A111818) of triangle A078536, which shifts columns left and up under matrix 4th power; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111819 extends TriangleSelector {

  /** Construct the sequence. */
  public A111819() {
    super(0, new A111818(), 0, n -> new int[] {n, 0});
  }
}
