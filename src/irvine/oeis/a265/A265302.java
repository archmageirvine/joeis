package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265302 Decimal expansion of Sum_{k&gt;=1} (c(2k)-c(2k-1)), where c = convergents to sqrt(6).
 * @author Gregory Morse
 */
public class A265302 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265302() {
    super(0, CR.SIX.sqrt(), k -> k == 0 ? 2 : ((k & 1) == 1 ? 2 : 4), 0);
  }
}
