package irvine.oeis.a269;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A269720 Decimal expansion of Sum_{n&gt;=1} (Pi/n - sin(Pi/n)).
 * @author Gregory Morse
 */
public class A269720 extends RapidZetaSum {

  /** Construct the sequence. */
  public A269720() {
    super(1, CR.ZERO, 1,
      k -> zeta(2 * k + 1).multiply(CR.PI.pow(2 * k + 1)).divide(Functions.FACTORIAL.z(2 * k + 1)).multiply((k & 1) == 1 ? 1 : -1));
  }
}
