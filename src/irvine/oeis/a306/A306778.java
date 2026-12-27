package irvine.oeis.a306;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A306778 Decimal expansion of Sum_{k&gt;=2} (-1)^k * zeta(k) * zeta(3*k) / k.
 * @author Gregory Morse
 */
public class A306778 extends RapidZetaSum {

  /** Construct the sequence. */
  public A306778() {
    super(0, CR.ONE.subtract(CR.LOG2), 2, k -> zeta(k).multiply(zeta(3 * k)).subtract(1).divide(k).multiply((k & 1) == 0 ? 1 : -1));
  }
}
