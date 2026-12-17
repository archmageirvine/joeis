package irvine.oeis.a078;

import irvine.oeis.prime.PrimeGapPatterns;

/**
 * A078862 Smallest primes from A031924, each belonging to those different residue class of mod 210 which are listed in A078861. Arranged according to possible least positive residues mod 210.
 * @author Georg Fischer
 */
public class A078862 extends PrimeGapPatterns {

  /** Construct the sequence. */
  public A078862() {
    super(1, 6, Order.FIRST);
  }
}
