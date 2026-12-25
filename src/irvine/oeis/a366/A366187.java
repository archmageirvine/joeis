package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.transform.BernoulliDerivativeDenominators;

/**
 * A366187 Positive integers k such that the fourth derivative of the k-th Bernoulli polynomial B(k, x) contains only integer coefficients.
 * @author Gregory Morse
 */
public class A366187 extends FilterPositionSequence {
  /** Construct the sequence. */
  public A366187() {
    super(1, 1, new BernoulliDerivativeDenominators(1, 1, 4), Z.ONE);
  }
}
