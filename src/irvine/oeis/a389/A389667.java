package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A389667 Decimal expansion of Sum_{k&gt;=1} (zeta(2*k+1)-1)/(2*k+3).
 * @author Gregory Morse
 */
public class A389667 extends RapidZetaSum {

  /** Construct the sequence. */
  public A389667() {
    super(0, CR.ZERO, 1, k -> zeta(2 * k + 1).subtract(1).divide(2L * k + 3));
  }
}
