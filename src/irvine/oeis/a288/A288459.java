package irvine.oeis.a288;

import irvine.math.z.Binomial;
import irvine.oeis.a002.A002895;
import irvine.oeis.transform.ChebyshevMomentSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A288459 Chebyshev coefficients of density of states of 4D hypercubic lattice.
 * @author Gregory Morse
 */
public class A288459 extends ChebyshevMomentSequence {

  /** Construct the sequence. */
  public A288459() {
    super(new SimpleTransformSequence(new A002895(), (n, v) -> v.multiply(Binomial.binomial(2L * n, n))), 8, 2);
  }
}
