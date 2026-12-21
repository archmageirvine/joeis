package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111844 Column 0 of the matrix logarithm (A111843) of triangle A111840, which shifts columns left and up under matrix cube; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111844 extends TriangleSelector {

  /** Construct the sequence. */
  public A111844() {
    super(0, new A111843(), 0, n -> new int[] {n, 0});
  }
}
