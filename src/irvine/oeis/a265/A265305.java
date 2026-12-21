package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265305 Decimal expansion of Sum_{k&gt;=1} (c(2k)-c(2k-1)), where c = convergents to sqrt(8).
 * @author Gregory Morse
 */
public class A265305 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265305() {
    super(1, CR.EIGHT.sqrt(), k -> k == 0 ? 2 : ((k & 1) == 1 ? 1 : 4), 0);
  }
}
