package irvine.oeis.a113;

import irvine.oeis.triangle.AdjacentPowerTriangle;

/**
 * A113106 Triangle T, read by rows, that satisfies the recurrence: T(n,k) = [T^5](n-1,k-1) + [T^5](n-1,k) for n&gt;k&gt;=0, with T(n,n)=1 for n&gt;=0, where T^5 is the matrix 5th power of T.
 * @author Gregory Morse
 */
public class A113106 extends AdjacentPowerTriangle {

  /** Construct the sequence. */
  public A113106() {
    super(5);
  }
}
