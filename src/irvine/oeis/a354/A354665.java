package irvine.oeis.a354;

import irvine.oeis.triangle.StridedBoardTriangle;

/**
 * A354665 Triangle read by rows, T(n,k) = T(n-1,k) + T(n-1,k-1) - T(n-2,k-1) + T(n-2,k-2) + T(n-3,k-1) - T(n-3,k-3) + delta(n,0)*delta(k,0) - delta(n,1)*delta(k,1), T(n&lt;k,k) = T(n,k&lt;0) = 0.
 * @author Gregory Morse
 */
public class A354665 extends StridedBoardTriangle {

  /** Construct the sequence. */
  public A354665() {
    super(2, 3, false);
  }
}
