package irvine.oeis.a215;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A215240 Sum of the numbers p such that phi(p) = n, where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A215240 extends LambdaSequence {

  /** Construct the sequence. */
  public A215240() {
    super(1, n -> InverseEuler.inversePhi(n).stream().reduce(Z.ZERO, Z::add));
  }
}
