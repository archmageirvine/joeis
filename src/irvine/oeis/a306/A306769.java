package irvine.oeis.a306;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A306769 Decimal expansion of Sum_{k&gt;=2} (-1)^k * Zeta(k)^2 / k.
 * @author Gregory Morse
 */
public class A306769 extends RapidZetaSum {

  /** Construct the sequence. */
  public A306769() {
    super(1, CR.ONE.subtract(CR.LOG2), 2, k -> zeta(k).square().subtract(1).divide(k).multiply((k & 1) == 0 ? 1 : -1));
  }
}
