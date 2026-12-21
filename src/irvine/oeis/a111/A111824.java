package irvine.oeis.a111;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A111824 Column 0 of the matrix logarithm (A111823) of triangle A111820, which shifts columns left and up under matrix 5th power; these terms are the result of multiplying the element in row n by n!.
 * @author Gregory Morse
 */
public class A111824 extends TriangleSelector {

  /** Construct the sequence. */
  public A111824() {
    super(0, new A111823(), 0, n -> new int[] {n, 0});
  }
}
