package irvine.oeis.a306;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A306774 Decimal expansion of Sum_{k&gt;=2} (-1)^k * zeta(k) * zeta(2*k) / k.
 * @author Gregory Morse
 */
public class A306774 extends RapidZetaSum {

  /** Construct the sequence. */
  public A306774() {
    super(0, CR.ONE.subtract(CR.LOG2), 2, k -> zeta(k).multiply(zeta(2 * k)).subtract(1).divide(k).multiply((k & 1) == 0 ? 1 : -1));
  }
}
