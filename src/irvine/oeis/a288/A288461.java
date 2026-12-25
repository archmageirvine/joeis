package irvine.oeis.a288;

import irvine.oeis.a002.A002899;
import irvine.oeis.transform.ChebyshevMomentSequence;

/**
 * A288461 Chebyshev coefficients of density of states of FCC lattice.
 * @author Gregory Morse
 */
public class A288461 extends ChebyshevMomentSequence {

  /** Construct the sequence. */
  public A288461() {
    super(new A002899(), 12, 1);
  }
}
