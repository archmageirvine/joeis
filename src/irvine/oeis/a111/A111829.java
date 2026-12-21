package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111829 Column 0 of the matrix logarithm (A111828) of triangle A111825, which shifts columns left and up under matrix 6th power; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111829 extends TriangleSelector {

  /** Construct the sequence. */
  public A111829() {
    super(0, new A111828(), 0, n -> new int[] {n, 0});
  }
}
