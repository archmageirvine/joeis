package irvine.oeis.a288;

import irvine.oeis.a002.A002897;
import irvine.oeis.transform.ChebyshevMomentSequence;

/**
 * A288455 Chebyshev coefficients of density of states of BCC lattice.
 * @author Gregory Morse
 */
public class A288455 extends ChebyshevMomentSequence {

  /** Construct the sequence. */
  public A288455() {
    super(new A002897(), 8, 2);
  }
}
