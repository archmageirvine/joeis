package irvine.oeis.a391;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A391215 Decimal expansion of Sum_{k&gt;=1} (-1)^k*sin(1/k^2) (negated).
 * @author Gregory Morse
 */
public class A391215 extends RapidZetaSum {

  /** Construct the sequence. */
  public A391215() {
    super(0, CR.ZERO, 0,
      k -> zeta(4 * k + 2).multiply(CR.ONE.subtract(CR.ONE.shiftRight(4 * k + 1))).divide(Functions.FACTORIAL.z(2 * k + 1)).multiply((k & 1) == 0 ? 1 : -1));
  }
}
