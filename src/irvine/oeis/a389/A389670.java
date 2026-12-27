package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A389670 Decimal expansion of Sum_{k&gt;=2} zeta(k) / (k * (k+1) * (k+2)).
 * @author Gregory Morse
 */
public class A389670 extends RapidZetaSum {

  /** Construct the sequence. */
  public A389670() {
    super(0, CR.ONE.divide(12), 2, k -> zeta(k).subtract(1).divide(k).divide(k + 1).divide(k + 2));
  }
}
