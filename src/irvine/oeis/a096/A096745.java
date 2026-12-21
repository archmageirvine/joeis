package irvine.oeis.a096;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A096745 Column with index 1 of triangle A096744, which shifts one place diagonally left and upward under the matrix cube operation.
 * @author Gregory Morse
 */
public class A096745 extends TriangleSelector {

  /** Construct the sequence. */
  public A096745() {
    super(1, new A096744(), 0, n -> new int[] {n, 1});
  }
}
