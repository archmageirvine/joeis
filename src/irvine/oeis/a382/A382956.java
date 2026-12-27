package irvine.oeis.a382;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A382956 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where A(n,k) = [x^n * y^k] Product_{p prime} 1/(1 - x^p - y^p).
 * @author Gregory Morse
 */
public class A382956 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A382956() {
    super(-1, -1, -1, Power.CONSTANT, Support.PRIME, false);
  }
}
