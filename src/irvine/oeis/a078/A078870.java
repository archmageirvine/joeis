package irvine.oeis.a078;

import irvine.oeis.prime.PrimeGapPatterns;

/**
 * A078870 Decimal concatenations of the 38 quintuples (d1,d2,d3,d4,d5) with elements in {2,4,6} for which there exists a prime p &gt;= 7 such that the differences between the 6 consecutive primes starting with p are (d1,d2,d3,d4,d5).
 * @author Georg Fischer
 */
public class A078870 extends PrimeGapPatterns {

  /** Construct the sequence. */
  public A078870() {
    super(5, 0, Order.PATTERNS);
  }
}
