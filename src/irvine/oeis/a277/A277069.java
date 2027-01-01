package irvine.oeis.a277;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A277069 Decimal expansion of the real part of the root of the function x^y = y.
 * @author Gregory Morse
 */
public class A277069 extends DecimalExpansionSequence {

  // For x < 0 and y = it, log(y) = y(log|x| + i Pi) gives
  // log(t) = -Pi t and log|x| = Pi/(2t).
  private static final CR T = LambertW.principal(CR.PI).divide(CR.PI);

  /** Construct the sequence. */
  public A277069() {
    super(2, CR.HALF_PI.divide(T).exp());
  }
}
