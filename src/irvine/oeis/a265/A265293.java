package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265293 Decimal expansion of Sum_{n &gt;= 1} (c(2*n) - c(2*n-1)), where c(n) = the n-th convergent to x = sqrt(2).
 * @author Gregory Morse
 */
public class A265293 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265293() {
    super(0, CR.SQRT2, k -> k == 0 ? 1 : 2, 0);
  }
}
