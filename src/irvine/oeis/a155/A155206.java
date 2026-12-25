package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A155206 G.f.: A(x) = exp( Sum_{n&gt;=1} (3^n - 1)^n/2^(n-1) * x^n/n ), a power series in x with integer coefficients.
 * @author Gregory Morse
 */
public class A155206 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A155206() {
    super(new LambdaSequence(1, k -> Z.THREE.pow(k).subtract(1).pow(k).shiftRight(k - 1)));
  }
}
