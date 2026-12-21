package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265288 Decimal expansion of Sum_{n &gt;= 1} (phi - c(2*n-1)), where phi is the golden ratio (A001622), and c(n) is the n-th convergent to the continued fraction expansion of phi.
 * @author Gregory Morse
 */
public class A265288 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265288() {
    super(0, CR.PHI, k -> 1, -1);
  }
}
