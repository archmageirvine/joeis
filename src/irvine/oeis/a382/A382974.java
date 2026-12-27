package irvine.oeis.a382;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A382974 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) = [x^n * y^k] Product_{j&gt;=1} 1/(1 - x^j + y^j).
 * @author Gregory Morse
 */
public class A382974 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A382974() {
    super(-1, 1, -1, Power.CONSTANT, Support.ALL, false);
  }
}
