package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111839 Column 0 of the matrix logarithm (A111838) of triangle A111835, which shifts columns left and up under matrix 8th power; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111839 extends TriangleSelector {

  /** Construct the sequence. */
  public A111839() {
    super(0, new A111838(), 0, n -> new int[] {n, 0});
  }
}
