package irvine.oeis.a368;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A368151 Triangular array T(n,k), read by rows: coefficients of strong divisibility sequence of polynomials p(1,x) = 1, p(2,x) = 1 + 3x, p(n,x) = u*p(n-1,x) + v*p(n-2,x) for n &gt;=3, where u = p(2,x), v = 2 - x^2.
 * = 1, p(2,x) = 1 + 3x, p(n,x) = u*p(n-1,x) + v*p(n-2,x) for n &gt;=3, where u = p(2,x), v = 2 - x^2.
 * @author Gregory Morse
 */
public class A368151 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A368151() {
    super(0, "1", "1,-1,-3,-2,0,1");
    setOffset(1);
  }
}
