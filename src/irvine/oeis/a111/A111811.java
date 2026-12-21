package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111811 Column 0 of the matrix logarithm (A111810) of triangle A098539, which shifts columns left and up under matrix square; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111811 extends TriangleSelector {

  /** Construct the sequence. */
  public A111811() {
    super(0, new A111810(), 0, n -> new int[] {n, 0});
  }
}
