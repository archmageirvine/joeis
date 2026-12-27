package irvine.oeis.a303;

import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.PrimeLogSum;

/**
 * A303493 Decimal expansion of Sum_{p prime} log(p)/p^3.
 * @author Gregory Morse
 */
public class A303493 extends DecimalExpansionSequence {

  protected A303493(final int s) {
    super(0, new PrimeLogSum(s, true));
  }

  /** Construct the sequence. */
  public A303493() {
    this(3);
  }
}
