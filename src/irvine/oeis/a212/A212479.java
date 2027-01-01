package irvine.oeis.a212;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A212479 Decimal expansion of the absolute value of infinite power tower of i.
 * @author Gregory Morse
 */
public class A212479 extends DecimalExpansionSequence {

  private static final CR B = A212480.angle(CR.HALF_PI);

  /** Construct the sequence. */
  public A212479() {
    super(0, B.divide(CR.HALF_PI).divide(B.cos()));
  }
}
