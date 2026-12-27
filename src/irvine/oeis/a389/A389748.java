package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A389748 Decimal expansion of Sum_{k&gt;=2} zeta(k)/(k*(k+1)*2^k).
 * @author Gregory Morse
 */
public class A389748 extends RapidZetaSum {

  /** Construct the sequence. */
  public A389748() {
    super(0, CR.ZERO, 2, k -> zeta(k).shiftRight(k).divide(k).divide(k + 1));
  }
}
