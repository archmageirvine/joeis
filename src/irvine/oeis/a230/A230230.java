package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A230230 Number of ways to write 2*n = p + q with p, q, 3*p - 10, 3*q + 10 all prime.
 * @author Gregory Morse
 */
public class A230230 extends LambdaSequence {

  /** Construct the sequence. */
  public A230230() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.TWO.multiply(n).subtract(2)).longValueExact(),
        i -> (((Functions.PRIME.z(i).compareTo(Z.THREE) > 0) && Functions.PRIME.z(i).multiply(3)
        .subtract(10).isProbablePrime()) && (Z.TWO.multiply(n)
        .subtract(Functions.PRIME.z(i)).isProbablePrime() && Z.TWO.multiply(n)
        .subtract(Functions.PRIME.z(i)).multiply(3).add(10).isProbablePrime())) ? Z.ONE : Z.ZERO));
  }
}
