package irvine.oeis.a276;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A276761 Decimal expansion of the modulus of the fixed point of -exp(z) in C congruent with the branch K=1 of log(z)+2*Pi*K*i.
 * @author Gregory Morse
 */
public class A276761 extends DecimalExpansionSequence {

  private static final CR B = new A276760().getCR();

  /** Construct the sequence. */
  public A276761() {
    super(1, B.divide(B.sin()).abs());
  }
}
