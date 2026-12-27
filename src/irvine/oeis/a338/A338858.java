package irvine.oeis.a338;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A338858 Decimal expansion of Sum_{k&gt;=0} (zeta(4*k+3)-1).
 * @author Gregory Morse
 */
public class A338858 extends RapidZetaSum {

  /** Construct the sequence. */
  public A338858() {
    super(0, CR.ZERO, 0, k -> zeta(4 * k + 3).subtract(1));
  }
}
