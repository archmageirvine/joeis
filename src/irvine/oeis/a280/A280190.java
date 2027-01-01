package irvine.oeis.a280;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A280190 Base-60 (Babylonian or sexagesimal) expansion of sine of 3 degrees.
 * @author Gregory Morse
 */
public class A280190 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A280190() {
    super(1, CR.PI.divide(60).sin(), CR.valueOf(60), -1);
  }
}
