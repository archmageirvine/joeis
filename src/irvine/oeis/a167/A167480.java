package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A167480 a(n)= primepi(n) if n is prime, otherwise a(n)=prime(n).
 * @author Gregory Morse
 */
public class A167480 extends LambdaSequence {

  /** Construct the sequence. */
  public A167480() {
    super(1, n ->
      Z.valueOf(n).isProbablePrime() ? Functions.PRIME_PI.z(n) : Functions.PRIME.z(n));
  }
}
