package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.cons.ConvergentErrorSum;

/**
 * A265294 Decimal expansion of Sum_{n&gt;=1} (x - c(2n-1)), where c = convergents to (x = sqrt(3)).
 * @author Gregory Morse
 */
public class A265294 extends ConvergentErrorSum {

  /** Construct the sequence. */
  public A265294() {
    super(0, CR.THREE.sqrt(), k -> k == 0 || (k & 1) == 1 ? 1 : 2, -1);
  }
}
