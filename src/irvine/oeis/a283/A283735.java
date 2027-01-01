package irvine.oeis.a283;

import irvine.math.cr.CR;
import irvine.oeis.cons.RealBaseExpansionSequence;

/**
 * A283735 Expansion of 10 in base Pi.
 * @author Gregory Morse
 */
public class A283735 extends RealBaseExpansionSequence {

  /** Construct the sequence. */
  public A283735() {
    super(3, CR.TEN, CR.PI, 2);
  }
}
