package irvine.oeis.a307;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A307106 Decimal expansion of Sum_{k&gt;=2} (-1)^k * Zeta(k)^3 / k.
 * @author Gregory Morse
 */
public class A307106 extends RapidZetaSum {

  /** Construct the sequence. */
  public A307106() {
    super(1, CR.ONE.subtract(CR.LOG2), 2, k -> zeta(k).pow(3).subtract(1).divide(k).multiply((k & 1) == 0 ? 1 : -1));
  }
}
