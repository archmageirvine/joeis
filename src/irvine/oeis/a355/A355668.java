package irvine.oeis.a355;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A355668 Array read by upwards antidiagonals T(n,k) = J(k) + n*J(k+1) where J(n) = A001045(n) is the Jacobsthal numbers.
 * numbers.
 * @author Gregory Morse
 */
public class A355668 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A355668() {
    super(0, "0,1,1,0,-1,0", "1,-2,-1,1,2,-2,0,-1,4,0,0,0,-2,0,0");
  }
}
