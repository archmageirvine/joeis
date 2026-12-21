package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111849 Column 0 of the matrix logarithm (A111848) of triangle A111845, which shifts columns left and up under matrix 4th power; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111849 extends TriangleSelector {

  /** Construct the sequence. */
  public A111849() {
    super(0, new A111848(), 0, n -> new int[] {n, 0});
  }
}
