package irvine.oeis.a288;

import irvine.oeis.a002.A002898;
import irvine.oeis.transform.ChebyshevMomentSequence;

/**
 * A288460 Chebyshev coefficients of density of states of triangular lattice.
 * @author Gregory Morse
 */
public class A288460 extends ChebyshevMomentSequence {

  /** Construct the sequence. */
  public A288460() {
    super(new A002898(), 6, 1);
  }
}
