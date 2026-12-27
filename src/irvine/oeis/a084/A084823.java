package irvine.oeis.a084;

import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A084823 Decimal expansion of x, where x is the unique number, given floor(x)=0, having the property that the signature sequence of x is equal to the continued fraction expansion of x.
 * @author Gregory Morse
 */
public class A084823 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A084823() {
    super(0, new DecimalExpansionFromContinuedFractionSequence(1, new A084822()).getCR().inverse());
  }
}
