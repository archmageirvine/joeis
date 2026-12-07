package irvine.oeis.a113;

import irvine.oeis.triangle.AdjacentPowerTriangle;

/**
 * A113095 Triangle T, read by rows, that satisfies the recurrence: T(n,k) = [T^4](n-1,k-1) + [T^4](n-1,k) for n&gt;k&gt;=0, with T(n,n)=1 for n&gt;=0, where T^4 is the matrix 4th power of T.
 * n&gt;k&gt;=0, with T(n,n)=1 for n&gt;=0, where T^4 is the matrix 4th power of T.
 * @author Gregory Morse
 */
public class A113095 extends AdjacentPowerTriangle {

  /** Construct the sequence. */
  public A113095() {
    super(4);
  }
}
