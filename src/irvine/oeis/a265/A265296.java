package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265296 Decimal expansion of Sum_{n &gt;= 1} (c(2*n) - c(2*n-1)), where c(n) = the n-th convergent to x = sqrt(3).
 * @author Gregory Morse
 */
public class A265296 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265296() {
    super(1, CR.THREE.sqrt(), k -> k == 0 || (k & 1) == 1 ? 1 : 2, 0);
  }
}
