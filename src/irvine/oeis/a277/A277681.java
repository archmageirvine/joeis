package irvine.oeis.a277;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A277681 Decimal expansion of the real part of the fixed point of exp(z) in C congruent with the branch K=1 of log(z)+2*Pi*K*i.
 * @author Gregory Morse
 */
public class A277681 extends DecimalExpansionSequence {

  private static final CR B = new A277682().getCR();

  /** Construct the sequence. */
  public A277681() {
    super(1, B.divide(B.tan()));
  }
}
