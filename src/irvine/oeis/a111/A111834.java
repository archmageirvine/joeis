package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111834 Column 0 of the matrix logarithm (A111833) of triangle A111830, which shifts columns left and up under matrix 7th power; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111834 extends TriangleSelector {

  /** Construct the sequence. */
  public A111834() {
    super(0, new A111833(), 0, n -> new int[] {n, 0});
  }
}
