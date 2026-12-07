package irvine.oeis.a113;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A113090 Triangle T, read by rows, equal to the matrix cube of triangle A113084, which satisfies the recurrence: A113084(n,k) = [A113084^3](n-1,k-1) + [A113084^3](n-1,k).
 * A113084(n,k) = [A113084^3](n-1,k-1) + [A113084^3](n-1,k).
 * @author Gregory Morse
 */
public class A113090 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113090() {
    super(new A113084(), 3);
  }
}
