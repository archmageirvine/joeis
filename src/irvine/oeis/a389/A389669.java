package irvine.oeis.a389;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A389669 Decimal expansion of Sum_{k&gt;=2} (-1)^k * zeta(k) / ((k+1) * (k+2)).
 * @author Gregory Morse
 */
public class A389669 extends RapidZetaSum {

  /** Construct the sequence. */
  public A389669() {
    super(0, CR.LOG2.multiply(2).subtract(CR.FOUR.divide(3)), 2, k -> zeta(k).subtract(1).divide(k + 1).divide(k + 2).multiply((k & 1) == 0 ? 1 : -1));
  }
}
