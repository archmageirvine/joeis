package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.LogDerivativeTransform;

/**
 * A181316 G.f.: A(x) = exp( Sum_{n&gt;=1} 2*((3^n-1)/2)^(n-1)*x^n/n ).
 * @author Gregory Morse
 */
public class A181316 extends LogDerivativeTransform {

  /** Construct the sequence. */
  public A181316() {
    super(new LambdaSequence(1, k -> Z.THREE.pow(k).subtract(1).divide2().pow(k - 1).multiply2()));
  }
}
