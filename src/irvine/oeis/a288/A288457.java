package irvine.oeis.a288;

import irvine.oeis.a002.A002895;
import irvine.oeis.transform.ChebyshevMomentSequence;

/**
 * A288457 Chebyshev coefficients of density of states of diamond lattice.
 * @author Gregory Morse
 */
public class A288457 extends ChebyshevMomentSequence {

  /** Construct the sequence. */
  public A288457() {
    super(new A002895(), 4, 2);
  }
}
