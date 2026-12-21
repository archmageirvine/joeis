package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265295 Decimal expansion of Sum_{n &gt;= 1} (c(2*n) - x), where c(n) = the n-th convergent to x = sqrt(3).
 * @author Gregory Morse
 */
public class A265295 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265295() {
    super(0, CR.THREE.sqrt(), k -> k == 0 || (k & 1) == 1 ? 1 : 2, 1);
  }
}
