package irvine.oeis.a402;

import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A402270 Decimal expansion of Sum_{p prime} log(p) / (p^3 + 1).
 * @author Gregory Morse
 */
public class A402270 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A402270() {
    super(0, new PrimeLogSum(3, false).subtract(new PrimeLogSum(6, false).multiply(2)));
  }
}
