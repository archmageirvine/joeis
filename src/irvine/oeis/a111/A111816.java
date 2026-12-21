package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111816 Column 0 of the matrix logarithm (A111815) of triangle A078122, which shifts columns left and up under matrix cube; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111816 extends TriangleSelector {

  /** Construct the sequence. */
  public A111816() {
    super(0, new A111815(), 0, n -> new int[] {n, 0});
  }
}
