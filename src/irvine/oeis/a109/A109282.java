package irvine.oeis.a109;

import irvine.oeis.triangle.PreviousRowPowerTriangle;

/**
 * A109282 Triangle T, read by rows, that satisfies: T(n,k) = [T^3](n-1,k) for n&gt;k+1&gt;=1, with T(n,n) = 1 and T(n+1,n) = n+1 for n&gt;=0, where T^3 is the matrix cube of T.
 * T(n+1,n) = n+1 for n&gt;=0, where T^3 is the matrix cube of T.
 * @author Gregory Morse
 */
public class A109282 extends PreviousRowPowerTriangle {

  /** Construct the sequence. */
  public A109282() {
    super(n -> 3, true, false);
  }
}
