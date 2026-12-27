package irvine.oeis.a345;

import irvine.math.cr.CR;
import irvine.oeis.a083.A083281;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A345231 Decimal expansion of 1/sqrt(Pi) * Product_{p primes} sqrt(p*(p-1)) * log(p/(p-1)).
 * @author Gregory Morse
 */
public class A345231 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A345231() {
    super(0, new A083281().getCR().divide(CR.SQRT_PI));
  }
}
