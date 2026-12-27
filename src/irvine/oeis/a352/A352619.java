package irvine.oeis.a352;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A352619 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * zeta(2k+1)/(2k+1).
 * @author Gregory Morse
 */
public class A352619 extends RapidZetaSum {

  /** Construct the sequence. */
  public A352619() {
    super(0, CR.ONE.subtract(CR.PI.divide(4)), 1, k -> zeta(2 * k + 1).subtract(1).divide(2L * k + 1).multiply((k & 1) == 0 ? -1 : 1));
  }
}
