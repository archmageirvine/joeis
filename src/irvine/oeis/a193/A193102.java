package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FromLogDerivative;

/**
 * A193102 G.f.: exp( Sum_{n&gt;=1} 2*sigma(n*3^n)*x^n/n ).
 * @author Gregory Morse
 */
public class A193102 extends FromLogDerivative {

  /** Construct the sequence. */
  public A193102() {
    super(new LambdaSequence(1, n -> Functions.SIGMA1.z(Z.THREE.pow(n).multiply(n)).multiply2()));
  }
}
