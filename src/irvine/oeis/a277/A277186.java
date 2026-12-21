package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A277186 Sum of primes within 2n-wide closed interval centered upon prime(n).
 * @author Gregory Morse
 */
public class A277186 extends LambdaSequence {

  /** Construct the sequence. */
  public A277186() {
    super(1, n ->
      Integers.SINGLETON.sum(Functions.PRIME.z(n).subtract(n).longValueExact(), Functions.PRIME.z(n)
        .add(n).longValueExact(), k -> (Z.valueOf(k).isProbablePrime() ? Z.ONE : Z.ZERO).multiply(k)));
  }
}
