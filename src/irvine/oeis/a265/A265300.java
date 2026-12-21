package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265300 Decimal expansion of Sum_{k&gt;=1} (x-c(2k-1)), where c = convergents to (x = sqrt(6)).
 * @author Gregory Morse
 */
public class A265300 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265300() {
    super(0, CR.SIX.sqrt(), k -> k == 0 ? 2 : ((k & 1) == 1 ? 2 : 4), -1);
  }
}
