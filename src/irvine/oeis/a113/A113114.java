package irvine.oeis.a113;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A113114 Triangle T, read by rows, equal to the matrix 5th power of triangle A113106, which satisfies the recurrence: A113106(n,k) = [A113106^5](n-1,k-1) + [A113106^5](n-1,k).
 * @author Gregory Morse
 */
public class A113114 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113114() {
    super(new A113106(), 5);
  }
}
