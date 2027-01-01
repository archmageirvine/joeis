package irvine.oeis.a353;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A353129 Expansion of sqrt(Pi) in base Pi.
 * @author Gregory Morse
 */
public class A353129 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A353129() {
    super(1, CR.PI.sqrt(), CR.PI, 0);
  }
}
