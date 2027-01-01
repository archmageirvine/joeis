package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A110192 Least k &gt; n such that phi(k) = 2*phi(n), where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A110192 extends LambdaSequence {

  /** Construct the sequence. */
  public A110192() {
    super(1, n -> InverseEuler.inversePhi(Functions.PHI.z(n).multiply2()).higher(Z.valueOf(n)));
  }
}
