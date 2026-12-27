package irvine.oeis.a256;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A256920 Decimal expansion of Sum_{k&gt;=1} (-1)^k*(zeta(4k)-1) (negated).
 * @author Gregory Morse
 */
public class A256920 extends RapidZetaSum {

  /** Construct the sequence. */
  public A256920() {
    super(0, CR.ZERO, 1, k -> zeta(4 * k).subtract(1).multiply((k & 1) == 0 ? -1 : 1));
  }
}
