package irvine.oeis.a339;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A339605 Decimal expansion of Sum_{k&gt;=1} (zeta(3*k+1) - 1).
 * @author Gregory Morse
 */
public class A339605 extends RapidZetaSum {

  /** Construct the sequence. */
  public A339605() {
    super(0, CR.ZERO, 1, k -> zeta(3 * k + 1).subtract(1));
  }
}
