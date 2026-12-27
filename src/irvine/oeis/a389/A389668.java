package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A389668 Decimal expansion of Sum_{k&gt;=2} (-1)^k * (zeta(k)-1) / (k+2).
 * @author Gregory Morse
 */
public class A389668 extends RapidZetaSum {

  /** Construct the sequence. */
  public A389668() {
    super(0, CR.ZERO, 2, k -> zeta(k).subtract(1).divide(k + 2).multiply((k & 1) == 0 ? 1 : -1));
  }
}
