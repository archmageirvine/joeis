package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A155208 G.f.: A(x) = exp( Sum_{n&gt;=1} (4^n + 1)^n * x^n/n ), a power series in x with integer coefficients.
 * @author Gregory Morse
 */
public class A155208 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A155208() {
    super(new LambdaSequence(1, k -> Z.FOUR.pow(k).add(1).pow(k)));
  }
}
