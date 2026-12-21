package irvine.oeis.a233;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A233566 a(n) = |{0 &lt; p &lt; n: p and p*phi(n-p) - 1 are both prime}|, where phi(.) is Euler's totient function (A000010).
 * @author Gregory Morse
 */
public class A233566 extends LambdaSequence {

  /** Construct the sequence. */
  public A233566() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        k -> Functions.PRIME.z(k).multiply(Functions.PHI.z(Z.valueOf(n).subtract(Functions.PRIME.z(k))))
        .subtract(1).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
