package irvine.oeis.a302;

import irvine.oeis.a002.A002808;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A302937 Decimal expansion of continued fraction 1/(4+1/(6+1/(8+1/(9+1/(10+...))))).
 * @author Gregory Morse
 */
public class A302937 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A302937() {
    super(0, new DecimalExpansionFromContinuedFractionSequence(0, new A002808()).getCR().inverse());
  }
}
