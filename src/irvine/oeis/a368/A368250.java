package irvine.oeis.a368;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A368250 Decimal expansion of Sum_{k&gt;=2} (zeta(k)/zeta(2*k) - 1).
 * @author Gregory Morse
 */
public class A368250 extends RapidZetaSum {

  /** Construct the sequence. */
  public A368250() {
    super(0, CR.ZERO, 2, k -> zeta(k).divide(zeta(2 * k)).subtract(1));
  }
}
