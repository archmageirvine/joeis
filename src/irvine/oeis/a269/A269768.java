package irvine.oeis.a269;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A269768 Decimal expansion of Sum_{n&gt;=2} (-1)^n * zeta(n)/n!.
 * @author Gregory Morse
 */
public class A269768 extends RapidZetaSum {

  /** Construct the sequence. */
  public A269768() {
    super(0, CR.ZERO, 2, k -> zeta(k).divide(Functions.FACTORIAL.z(k)).multiply((k & 1) == 0 ? 1 : -1));
  }
}
