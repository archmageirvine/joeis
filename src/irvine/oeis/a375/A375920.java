package irvine.oeis.a375;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A375920 Decimal expansion of Sum_{n&gt;=2} (zeta(n)^n - 1).
 * @author Gregory Morse
 */
public class A375920 extends RapidZetaSum {

  /** Construct the sequence. */
  public A375920() {
    super(1, CR.ZERO, 2, k -> zeta(k).pow(k).subtract(1));
  }
}
