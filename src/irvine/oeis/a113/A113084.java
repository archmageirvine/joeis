package irvine.oeis.a113;

import irvine.oeis.triangle.AdjacentPowerTriangle;

/**
 * A113084 Triangle T, read by rows, that satisfies the recurrence: T(n,k) = [T^3](n-1,k-1) + [T^3](n-1,k) for n&gt;k&gt;=0, with T(n,n)=1 for n&gt;=0, where T^3 is the matrix third power of T.
 * @author Gregory Morse
 */
public class A113084 extends AdjacentPowerTriangle {

  /** Construct the sequence. */
  public A113084() {
    super(3);
  }
}
