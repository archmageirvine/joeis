package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111814 Column 0 of the matrix logarithm (A111813) of triangle A078121, which shifts columns left and up under matrix square; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111814 extends TriangleSelector {

  /** Construct the sequence. */
  public A111814() {
    super(0, new A111813(), 0, n -> new int[] {n, 0});
  }
}
