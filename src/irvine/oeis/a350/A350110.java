package irvine.oeis.a350;

import irvine.oeis.triangle.StridedBoardTriangle;

/**
 * A350110 Triangle read by rows, T(n,k) = T(n-1,k) + T(n-1,k-1) - T(n-2,k-1) + T(n-3,k-1) + T(n-3,k-2) + T(n-3,k-3) - T(n-4,k-3) - T(n-4,k-4) + delta(n,0)*delta(k,0) - delta(n,1)*delta(k,1), T(n&lt;k,k) = T(n,k&lt;0) = 0.
 * @author Gregory Morse
 */
public class A350110 extends StridedBoardTriangle {

  /** Construct the sequence. */
  public A350110() {
    super(3, 2, false);
  }
}
