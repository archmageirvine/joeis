package irvine.oeis.a368;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A368156 Triangular array T(n,k), read by rows: coefficients of strong divisibility sequence of polynomials p(1,x) = 1, p(2,x) = 1 + 2*x, p(n,x) = u*p(n-1,x) + v*p(n-2,x) for n &gt;= 3, where u = p(2,x), v = 1 + x^2.
 * = 1, p(2,x) = 1 + 2*x, p(n,x) = u*p(n-1,x) + v*p(n-2,x) for n &gt;= 3, where u = p(2,x), v = 1 + x^2.
 * @author Gregory Morse
 */
public class A368156 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A368156() {
    super(0, "1", "1,-1,-2,-1,0,-1");
    setOffset(1);
  }
}
