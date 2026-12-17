package irvine.oeis.a113;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A113101 Triangle T, read by rows, equal to the matrix 4th power of triangle A113095, which satisfies the recurrence: A113095(n,k) = [A113095^4](n-1,k-1) + [A113095^4](n-1,k).
 * @author Gregory Morse
 */
public class A113101 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113101() {
    super(new A113095(), 4);
  }
}
