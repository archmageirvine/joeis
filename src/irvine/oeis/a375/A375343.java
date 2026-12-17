package irvine.oeis.a375;

import irvine.oeis.base.DigitSumPowers;

/**
 * A375343 Numbers which are the sixth powers of their digit sum.
 * @author Georg Fischer
 */
public class A375343 extends DigitSumPowers {

  /** Construct the sequence. */
  public A375343() {
    super(1, 6, Output.POWER);
  }
}
