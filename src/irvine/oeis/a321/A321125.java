package irvine.oeis.a321;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A321125 T(n,k) = b(n+k) - (2*b(n)*b(k) + 1)*b(n*k) + b(n) + b(k) + 1, where b(n) = A154272(n+1), square array read by antidiagonals (n &gt;= 0, k &gt;= 0).
 * read by antidiagonals (n &gt;= 0, k &gt;= 0).
 * @author Gregory Morse
 */
public class A321125 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A321125() {
    super(0, "1,0,0,0,1,0,0,-1,-1,0,0,0,3,0,0,0,0,-1,-1,0,0", "1,-1,-1,0,1,0");
  }
}
