package irvine.oeis.a347;

import irvine.oeis.a002.A002378;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A347052 Decimal expansion of the continued fraction 1/(1*2 + 1/(2*3 + 1/(3*4 + 1/(4*5 + 1/(5*6 + ...))))).
 * @author Gregory Morse
 */
public class A347052 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A347052() {
    super(0, new DecimalExpansionFromContinuedFractionSequence(0, new A002378().skip(1)).getCR().inverse());
  }
}
