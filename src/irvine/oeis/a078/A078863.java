package irvine.oeis.a078;

import irvine.oeis.prime.PrimeGapPatterns;

/**
 * A078863 Smallest primes from A029710, each belonging to those different residue class of mod 210 which are listed in A078860. Arranged according to possible least positive residues mod 210.
 * @author Georg Fischer
 */
public class A078863 extends PrimeGapPatterns {

  /** Construct the sequence. */
  public A078863() {
    super(1, 4, Order.FIRST);
  }
}
