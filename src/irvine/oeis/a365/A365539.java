package irvine.oeis.a365;

import irvine.oeis.triangle.RationalFunctionArray;

/**
 * A365539 Array read by ascending antidiagonals: A(n,k) = [x^n] (1 + x^k)/((1 - x)^2*(1 - x^k)), with k &gt; 0.
 * @author Gregory Morse
 */
public class A365539 extends RationalFunctionArray {
  /** Construct the sequence. */
  public A365539() {
    super(0, 0, 1, "(1+x^K)/((1-x)^2*(1-x^K))");
    mDir = 1;
  }
}
