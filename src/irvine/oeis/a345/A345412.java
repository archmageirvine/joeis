package irvine.oeis.a345;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A345412 Decimal expansion of Sum_{k&gt;=1} 1/(2^k*zeta(2*k)).
 * @author Gregory Morse
 */
public class A345412 extends RapidZetaSum {

  /** Construct the sequence. */
  public A345412() {
    super(0, CR.ZERO, 1, k -> zeta(2 * k).inverse().shiftRight(k));
  }
}
