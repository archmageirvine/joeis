package irvine.oeis.a269;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A269574 Decimal expansion of Sum_{n&gt;=1} (1-cos(Pi/n)).
 * @author Gregory Morse
 */
public class A269574 extends RapidZetaSum {

  /** Construct the sequence. */
  public A269574() {
    super(1, CR.ZERO, 1,
      k -> zeta(2 * k).multiply(CR.PI.pow(2 * k)).divide(Functions.FACTORIAL.z(2 * k)).multiply((k & 1) == 1 ? 1 : -1));
  }
}
