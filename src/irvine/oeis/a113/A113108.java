package irvine.oeis.a113;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A113108 Triangle T, read by rows, equal to the matrix square of triangle A113106, which satisfies the recurrence: A113106(n,k) = [A113106^5](n-1,k-1) + [A113106^5](n-1,k).
 * @author Gregory Morse
 */
public class A113108 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113108() {
    super(new A113106(), 2);
  }
}
