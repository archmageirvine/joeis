package irvine.oeis.a078;

import irvine.oeis.prime.PrimeGapPatterns;

/**
 * A078861 Least positive residues [mod 210] representing those residue classes which can be smaller prime of a difference 6 taken from A031924.
 * @author Georg Fischer
 */
public class A078861 extends PrimeGapPatterns {

  /** Construct the sequence. */
  public A078861() {
    super(1, 6, Order.PATTERNS);
  }
}
