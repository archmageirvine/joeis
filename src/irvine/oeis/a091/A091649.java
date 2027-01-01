package irvine.oeis.a091;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A091649 Base-60 (Babylonian or sexagesimal) expansion of 2 Pi.
 * @author Gregory Morse
 */
public class A091649 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A091649() {
    super(1, CR.TAU, CR.valueOf(60), 0);
  }
}
