package irvine.oeis.a288;

import irvine.oeis.a002.A002893;
import irvine.oeis.transform.ChebyshevMomentSequence;

/**
 * A288456 Chebyshev coefficients of density of states of honeycomb lattice.
 * @author Gregory Morse
 */
public class A288456 extends ChebyshevMomentSequence {

  /** Construct the sequence. */
  public A288456() {
    super(new A002893(), 3, 2);
  }
}
