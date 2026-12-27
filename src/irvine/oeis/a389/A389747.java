package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A389747 Decimal expansion of Sum_{k&gt;=1} zeta(2*k+1)/((k+1)*(2*k+1)*(2*k+3)*4^k).
 * @author Gregory Morse
 */
public class A389747 extends RapidZetaSum {

  /** Construct the sequence. */
  public A389747() {
    super(0, CR.ZERO, 1, k -> zeta(2 * k + 1).shiftRight(2 * k).divide(k + 1).divide(2L * k + 1).divide(2L * k + 3));
  }
}
