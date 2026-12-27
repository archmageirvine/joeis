package irvine.oeis.a339;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A339606 Decimal expansion of Sum_{k&gt;=0} (zeta(3*k+2)-1).
 * @author Gregory Morse
 */
public class A339606 extends RapidZetaSum {

  /** Construct the sequence. */
  public A339606() {
    super(0, CR.ZERO, 0, k -> zeta(3 * k + 2).subtract(1));
  }
}
