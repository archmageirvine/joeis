package irvine.oeis.a231;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A231132 Decimal expansion of sum_(n=2..infinity) (-1)^n*zeta(n)/n^2.
 * @author Gregory Morse
 */
public class A231132 extends RapidZetaSum {

  /** Construct the sequence. */
  public A231132() {
    super(0, CR.ONE.subtract(zeta(2).divide(2)), 2, k -> zeta(k).subtract(1).divide((long) k * k).multiply((k & 1) == 0 ? 1 : -1));
  }
}
