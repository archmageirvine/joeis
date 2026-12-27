package irvine.oeis.a381;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A381028 Decimal expansion of Sum_{k&gt;=1} zeta(2k)/((2k-1)*2^(2k)).
 * @author Gregory Morse
 */
public class A381028 extends RapidZetaSum {

  /** Construct the sequence. */
  public A381028() {
    super(0, CR.ZERO, 1, k -> zeta(2 * k).divide(2L * k - 1).shiftRight(2 * k));
  }
}
