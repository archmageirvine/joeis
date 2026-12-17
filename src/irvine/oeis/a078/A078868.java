package irvine.oeis.a078;

import irvine.oeis.prime.PrimeGapPatterns;

/**
 * A078868 Decimal concatenations of the quadruples (d1,d2,d3,d4) with elements in {2,4,6} for which there exists a prime p &gt;= 5 such that the differences between the 5 consecutive primes starting with p are (d1,d2,d3,d4).
 * @author Georg Fischer
 */
public class A078868 extends PrimeGapPatterns {

  /** Construct the sequence. */
  public A078868() {
    super(4, 0, Order.PATTERNS);
  }
}
