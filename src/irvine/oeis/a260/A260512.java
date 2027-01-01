package irvine.oeis.a260;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A260512 Base-60 (Babylonian or sexagesimal) expansion of the square root of Pi.
 * @author Gregory Morse
 */
public class A260512 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A260512() {
    super(1, CR.PI.sqrt(), CR.valueOf(60), 0);
  }
}
