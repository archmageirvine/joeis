package irvine.oeis.a202;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A202517 G.f.: exp( Sum_{n&gt;=1} (3^n - 2^n)^n * x^n/n ).
 * @author Gregory Morse
 */
public class A202517 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A202517() {
    super(new LambdaSequence(1, k -> Z.THREE.pow(k).subtract(Z.ONE.shiftLeft(k)).pow(k)));
  }
}
