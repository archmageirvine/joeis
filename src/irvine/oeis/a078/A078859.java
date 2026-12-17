package irvine.oeis.a078;

import irvine.oeis.prime.PrimeGapPatterns;

/**
 * A078859 Least positive residues (mod 210) representing those residue classes which can be the lesser of twin prime pairs (A001359).
 * @author Georg Fischer
 */
public class A078859 extends PrimeGapPatterns {

  /** Construct the sequence. */
  public A078859() {
    super(1, 2, Order.PATTERNS);
  }
}
