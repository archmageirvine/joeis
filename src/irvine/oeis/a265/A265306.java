package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265306 Decimal expansion of Sum_{k&gt;=1} (e-c(2k-1)), where c = convergents to e.
 * @author Gregory Morse
 */
public class A265306 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265306() {
    super(0, CR.E, k -> k == 0 ? 2 : (k % 3 == 2 ? 2 * ((k + 1) / 3) : 1), -1);
  }
}
