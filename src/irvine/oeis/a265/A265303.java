package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265303 Decimal expansion of Sum_{k&gt;=1} (x-c(2k-1)), where c = convergents to (x = sqrt(8)).
 * @author Gregory Morse
 */
public class A265303 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265303() {
    super(0, CR.EIGHT.sqrt(), k -> k == 0 ? 2 : ((k & 1) == 1 ? 1 : 4), -1);
  }
}
