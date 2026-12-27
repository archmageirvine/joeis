package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A403355 Decimal expansion of Sum_{k&gt;=2} floor(k/2) * (zeta(k) - 1).
 * @author Gregory Morse
 */
public class A403355 extends RapidZetaSum {

  /** Construct the sequence. */
  public A403355() {
    super(1, CR.ZERO, 2, k -> zeta(k).subtract(1).multiply(k / 2));
  }
}
