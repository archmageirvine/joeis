package irvine.oeis.a386;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A386712 Decimal expansion of Sum_{k&gt;=2} (zeta(k)-1)/(k+2).
 * @author Gregory Morse
 */
public class A386712 extends RapidZetaSum {

  /** Construct the sequence. */
  public A386712() {
    super(0, CR.ZERO, 2, k -> zeta(k).subtract(1).divide(k + 2));
  }
}
