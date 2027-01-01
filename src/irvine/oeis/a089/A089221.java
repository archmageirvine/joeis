package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A089221 a(n) = floor(sqrt(((prime(n) + primepi(n))/2)^2 + prime(n)*primepi(n))).
 * @author Gregory Morse
 */
public class A089221 extends LambdaSequence {

  /** Construct the sequence. */
  public A089221() {
    super(1, n -> Functions.PRIME.z(n).add(Functions.PRIME_PI.z(n)).square().add(Functions.PRIME.z(n).multiply(Functions.PRIME_PI.z(n)).multiply(4)).sqrt().divide2());
  }
}
