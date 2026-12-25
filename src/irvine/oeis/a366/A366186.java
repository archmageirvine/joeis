package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.transform.BernoulliDerivativeDenominators;

/**
 * A366186 Positive integers k such that the third derivative of the k-th Bernoulli polynomial B(k, x) contains only integer coefficients.
 * @author Gregory Morse
 */
public class A366186 extends FilterPositionSequence {
  /** Construct the sequence. */
  public A366186() {
    super(1, 1, new BernoulliDerivativeDenominators(1, 1, 3), Z.ONE);
  }
}
