package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A240718 Number of decompositions of 2n into an unordered sum of two primes, one of the two primes less than sqrt(2n-2).
 * @author Gregory Morse
 */
public class A240718 extends LambdaSequence {

  /** Construct the sequence. */
  public A240718() {
    super(1, n ->
      Integers.SINGLETON.sum(2, Functions.PRIME_PI.z(Z.TWO.multiply(n)
        .subtract(2).sqrt()).longValueExact(), i -> Z.TWO.multiply(n)
        .subtract(Functions.PRIME.z(i)).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
