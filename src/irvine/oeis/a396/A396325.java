package irvine.oeis.a396;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A396325 Decimal expansion of Sum_{k&gt;=1} zeta(2*k+1)/((k+2)*4^k).
 * @author Gregory Morse
 */
public class A396325 extends RapidZetaSum {

  /** Construct the sequence. */
  public A396325() {
    super(0, CR.ZERO, 1, k -> zeta(2 * k + 1).shiftRight(2 * k).divide(k + 2));
  }
}
