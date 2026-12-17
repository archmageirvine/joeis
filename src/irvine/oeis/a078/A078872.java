package irvine.oeis.a078;

import irvine.oeis.prime.PrimeGapPatterns;

/**
 * A078872 The quintuples (d1,d2,d3,d4,d5) with elements in {2,4,6} are listed in lexicographic order; for each quintuple, this sequence lists the smallest prime p &gt;= 7 such that the differences between the 6 consecutive primes starting with p are (d1,d2,d3,d4,d5), if such a prime exists.
 * @author Georg Fischer
 */
public class A078872 extends PrimeGapPatterns {

  /** Construct the sequence. */
  public A078872() {
    super(5, 0, Order.FIRST);
  }
}
