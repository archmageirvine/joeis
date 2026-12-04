package irvine.oeis.a118;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A118040 Triangle T, read by rows, equal to the matrix square of A118032 and also equal to a diagonal bisection of A118032; i.e., diagonal n of T equals diagonal 2*n of A118032: T(n,k) = A118032(2*n-k,k) for n &gt;= k &gt;= 0.
 * A118032; i.e., diagonal n of T equals diagonal 2*n of A118032: T(n,k) = A118032(2*n-k,k) for n &gt;= k &gt;= 0.
 * @author Gregory Morse
 */
public class A118040 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A118040() {
    super(new A118032(), 2);
  }
}
