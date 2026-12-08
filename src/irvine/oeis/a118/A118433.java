package irvine.oeis.a118;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A118433 Self-inverse triangle H, read by rows; a nontrivial matrix square-root of identity: H^2 = I, where H(n,k) = C(n,k)*(-1)^(floor((n+1)/2) - floor(k/2) + n - k) for n &gt;= k &gt;= 0.
 * = C(n,k)*(-1)^(floor((n+1)/2) - floor(k/2) + n - k) for n &gt;= k &gt;= 0.
 * @author Gregory Morse
 */
public class A118433 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A118433() {
    super(0, "1,1,-1,1,2,-1,1,1,1,1", "1,0,0,2,0,-2,0,0,0,0,1,0,2,0,1");
  }
}
