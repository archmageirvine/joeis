package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.transform.BernoulliDerivativeDenominators;

/**
 * A094960 Positive integers k such that the derivative of the k-th Bernoulli polynomial B(k,x) contains only integer coefficients.
 * @author Gregory Morse
 */
public class A094960 extends FilterPositionSequence {
  /** Construct the sequence. */
  public A094960() {
    super(1, 1, new BernoulliDerivativeDenominators(1, 1, 1), Z.ONE);
  }
}
