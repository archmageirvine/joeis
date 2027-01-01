package irvine.oeis.a269;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A269611 Decimal expansion of Sum_{n&gt;=1} (sin(Pi/n))^2.
 * @author Gregory Morse
 */
public class A269611 extends RapidZetaSum {

  /** Construct the sequence. */
  public A269611() {
    super(1, CR.ZERO, 1,
      k -> zeta(2 * k).divide(2).multiply(CR.TAU.pow(2 * k)).divide(Functions.FACTORIAL.z(2 * k)).multiply((k & 1) == 1 ? 1 : -1));
  }
}
