package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A300013 a(n) is the number of primes p such that both 2n-p and 2n+2-nextprime(p) are prime numbers.
 * @author Gregory Morse
 */
public class A300013 extends LambdaSequence {

  /** Construct the sequence. */
  public A300013() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.TWO.multiply(n)).longValueExact(), k -> (Z.TWO
        .multiply(n).subtract(Functions.PRIME.z(k)).isProbablePrime() && Z.TWO.multiply(n).add(2)
        .subtract(Functions.PRIME.z(Z.valueOf(k).add(1))).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
