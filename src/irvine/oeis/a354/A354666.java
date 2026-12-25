package irvine.oeis.a354;

import irvine.oeis.triangle.StridedBoardTriangle;

/**
 * A354666 Triangle read by rows, T(n,k) = T(n-1,k) + T(n-2,k-1) + 2*T(n-2,k-2) - T(n-3,k-1) - T(n-3,k-2) + T(n-4,k-1) + T(n-4,k-2) - T(n-4,k-3) - T(n-4,k-4) + delta(n,0)*delta(k,0) - delta(n,2)*(delta(k,1) + delta(k,2)), T(n&lt;k,k) = T(n,k&lt;0) = 0.
 * @author Gregory Morse
 */
public class A354666 extends StridedBoardTriangle {

  /** Construct the sequence. */
  public A354666() {
    super(2, 4, false);
  }
}
