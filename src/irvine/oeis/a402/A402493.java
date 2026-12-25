package irvine.oeis.a402;

import irvine.oeis.prime.PrimeProductSearch;

/**
 * A402493 a(n) = least k &gt;= 1 such that prime(n)*prime(n+1) + k*(prime(n+1) - prime(n)) is prime.
 * @author Gregory Morse
 */
public class A402493 extends PrimeProductSearch {

  /** Construct the sequence. */
  public A402493() {
    super(Mode.PRODUCT_PROGRESSION);
  }
}
