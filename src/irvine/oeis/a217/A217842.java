package irvine.oeis.a217;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A217842 Product of the numbers p such that phi(p) = n, where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A217842 extends LambdaSequence {

  /** Construct the sequence. */
  public A217842() {
    super(1, n -> InverseEuler.inversePhi(n).stream().reduce(Z.ONE, Z::multiply));
  }
}
