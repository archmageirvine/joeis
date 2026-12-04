package irvine.oeis.a113;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A113088 Triangle T, read by rows, equal to the matrix square of triangle A113084, which satisfies the recurrence: A113084(n,k) = [A113084^3](n-1,k-1) + [A113084^3](n-1,k).
 * A113084(n,k) = [A113084^3](n-1,k-1) + [A113084^3](n-1,k).
 * @author Gregory Morse
 */
public class A113088 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113088() {
    super(new A113084(), 2);
  }
}
