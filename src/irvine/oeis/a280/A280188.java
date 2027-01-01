package irvine.oeis.a280;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A280188 Base-60 (Babylonian or sexagesimal) expansion of sine of 1 degree.
 * @author Gregory Morse
 */
public class A280188 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A280188() {
    super(1, CR.PI.divide(180).sin(), CR.valueOf(60), -1);
  }
}
