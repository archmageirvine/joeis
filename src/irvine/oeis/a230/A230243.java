package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A230243 Number of primes p &lt; n with 3*p + 8 and (p-1)*n + 1 both prime.
 * @author Gregory Morse
 */
public class A230243 extends LambdaSequence {

  /** Construct the sequence. */
  public A230243() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        i -> (Functions.PRIME.z(i).multiply(3).add(8).isProbablePrime() && Functions.PRIME.z(i)
        .subtract(1).multiply(n).add(1).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
