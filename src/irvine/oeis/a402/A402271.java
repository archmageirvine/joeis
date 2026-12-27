package irvine.oeis.a402;

import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A402271 Decimal expansion of Sum_{p prime} log(p) / (p^4 + 1).
 * @author Gregory Morse
 */
public class A402271 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A402271() {
    super(0, new PrimeLogSum(4, false).subtract(new PrimeLogSum(8, false).multiply(2)));
  }
}
