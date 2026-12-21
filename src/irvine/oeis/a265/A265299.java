package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265299 Decimal expansion of sum{c(2n) - c(2n-1), n=1,2,...}, where c = convergents to (x = sqrt(5)).
 * @author Gregory Morse
 */
public class A265299 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265299() {
    super(0, CR.FIVE.sqrt(), k -> k == 0 ? 2 : 4, 0);
  }
}
