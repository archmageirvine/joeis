package irvine.oeis.a390;

import irvine.oeis.triangle.RationalFunctionArray;

/**
 * A390469 Array read by ascending antidiagonals: A(n,k) = [x^n] (1 - x^k)/(1 - 2*x + x^(1+k)), with k &gt;= 0.
 * @author Gregory Morse
 */
public class A390469 extends RationalFunctionArray {
  /** Construct the sequence. */
  public A390469() {
    super(0, 0, 0, "(1-x^K)/(1-2*x+x^(K+1))");
    mDir = 1;
  }
}
