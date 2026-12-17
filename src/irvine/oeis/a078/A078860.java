package irvine.oeis.a078;

import irvine.oeis.prime.PrimeGapPatterns;

/**
 * A078860 Least positive residues [mod 210] representing those residue classes which can be lesser of prime pairs from A029710.
 * @author Georg Fischer
 */
public class A078860 extends PrimeGapPatterns {

  /** Construct the sequence. */
  public A078860() {
    super(1, 4, Order.PATTERNS);
  }
}
