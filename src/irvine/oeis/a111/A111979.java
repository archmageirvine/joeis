package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111979 Column 0 of the matrix logarithm (A111978) of triangle A111975, which shifts columns left and up under matrix square; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111979 extends TriangleSelector {

  /** Construct the sequence. */
  public A111979() {
    super(0, new A111978(), 0, n -> new int[] {n, 0});
  }
}
