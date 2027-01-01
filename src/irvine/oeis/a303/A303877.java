package irvine.oeis.a303;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A303877 Expansion of 1 in base Pi, 1 = Sum_{n&gt;=0} a(n)/Pi^(n+1).
 * @author Gregory Morse
 */
public class A303877 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A303877() {
    super(0, CR.ONE, CR.PI, -1);
  }
}
