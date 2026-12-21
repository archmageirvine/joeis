package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265298 Decimal expansion of sum{c(2n) - x, n=1,2,...}, where c = convergents to (x = sqrt(5)).
 * @author Gregory Morse
 */
public class A265298 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265298() {
    super(0, CR.FIVE.sqrt(), k -> k == 0 ? 2 : 4, 1);
  }
}
