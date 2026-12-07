package irvine.oeis.a109;

import irvine.oeis.triangle.PreviousRowPowerTriangle;

/**
 * A109152 Triangle T, read by rows, that satisfies: T(n,k) = [T^2](n-1,k) for n&gt;k+1&gt;=1, with T(n,n) = 1 and T(n+1,n) = n+1 for n&gt;=0, where T^2 is the matrix square of T.
 * T(n+1,n) = n+1 for n&gt;=0, where T^2 is the matrix square of T.
 * @author Gregory Morse
 */
public class A109152 extends PreviousRowPowerTriangle {

  /** Construct the sequence. */
  public A109152() {
    super(n -> 2, true, false);
  }
}
