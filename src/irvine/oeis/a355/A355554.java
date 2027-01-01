package irvine.oeis.a355;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A355554 Sexagesimal expansion of 180/Pi.
 * @author Gregory Morse
 */
public class A355554 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A355554() {
    super(1, CR.valueOf(180).divide(CR.PI), CR.valueOf(60), 0);
  }
}
