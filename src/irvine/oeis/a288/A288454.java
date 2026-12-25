package irvine.oeis.a288;

import irvine.oeis.a002.A002894;
import irvine.oeis.transform.ChebyshevMomentSequence;

/**
 * A288454 Chebyshev coefficients of density of states of square lattice.
 * @author Gregory Morse
 */
public class A288454 extends ChebyshevMomentSequence {

  /** Construct the sequence. */
  public A288454() {
    super(new A002894(), 4, 2);
  }
}
