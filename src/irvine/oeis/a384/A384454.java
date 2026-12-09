package irvine.oeis.a384;

import irvine.oeis.QFactorialPolynomials;
import irvine.oeis.triangle.LambdaArray;

/**
 * A384454 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) is the n-th q-factorial number for q=-k.
 * q-factorial number for q=-k.
 * @author Gregory Morse
 */
public class A384454 extends LambdaArray {

  /** Construct the sequence. */
  public A384454() {
    super(0, (n, k) -> QFactorialPolynomials.evaluate(n, -k));
  }
}
