package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265292 Decimal expansion of Sum_{n &gt;= 1} (c(2*n) - x), where c(n) = the n-th convergent to x = sqrt(2).
 * @author Gregory Morse
 */
public class A265292 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265292() {
    super(0, CR.SQRT2, k -> k == 0 ? 1 : 2, 1);
  }
}
