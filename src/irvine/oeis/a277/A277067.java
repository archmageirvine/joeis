package irvine.oeis.a277;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A277067 Decimal expansion of value of x such that the solution y to the equation x^y = y has equal real and imaginary parts.
 * @author Gregory Morse
 */
public class A277067 extends DecimalExpansionSequence {

  // For x < 0 and y = t(1+i), log(y) = y(log|x| + i Pi) gives
  // log(sqrt(2)t) = Pi/4 - 2 Pi t and log|x| = Pi/(4t) - Pi.
  private static final CR T = LambertW.principal(CR.SQRT2.multiply(CR.PI).multiply(CR.PI.divide(4).exp())).divide(CR.TAU);

  /** Construct the sequence. */
  public A277067() {
    super(0, CR.PI.divide(T.multiply(4)).subtract(CR.PI).exp());
  }
}
