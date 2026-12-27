package irvine.oeis.a083;

import irvine.math.cr.CR;
import irvine.math.cr.LogPrimeSum;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A083343 Decimal expansion of constant B3 (or B_3) related to the Mertens constant.
 * @author Gregory Morse
 */
public class A083343 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A083343() {
    // Euler's constant plus the contributions from higher prime powers.
    super(1, CR.GAMMA.add(LogPrimeSum.sum(k -> 1)));
  }
}
