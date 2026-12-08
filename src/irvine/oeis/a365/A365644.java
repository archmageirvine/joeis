package irvine.oeis.a365;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A365644 Array read by ascending antidiagonals: A(n, k) = k*(10^n - 1)/9 with k &gt;= 0.
 * @author Gregory Morse
 */
public class A365644 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A365644() {
    super(0, "0,0,0,0,1,0", "1,-11,-2,10,22,1,0,-20,-11,0,0,0,10,0,0");
  }
}
