package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A155210 G.f.: A(x) = exp( Sum_{n&gt;=1} (4^n - 1)^n/3^(n-1) * x^n/n ), a power series in x with integer coefficients.
 * @author Gregory Morse
 */
public class A155210 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A155210() {
    super(new LambdaSequence(1, k -> Z.FOUR.pow(k).subtract(1).pow(k).divide(Z.THREE.pow(k - 1))));
  }
}
