package irvine.oeis.a288;

import irvine.oeis.a002.A002896;
import irvine.oeis.transform.ChebyshevMomentSequence;

/**
 * A288458 Chebyshev coefficients of density of states of cubic lattice.
 * @author Gregory Morse
 */
public class A288458 extends ChebyshevMomentSequence {

  /** Construct the sequence. */
  public A288458() {
    super(new A002896(), 6, 2);
  }
}
