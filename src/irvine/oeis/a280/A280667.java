package irvine.oeis.a280;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A280667 a(n) = number of primes of the form 4k + 1 such that 2n - 4k - 1 is prime.
 * @author Gregory Morse
 */
public class A280667 extends LambdaSequence {

  /** Construct the sequence. */
  public A280667() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.TWO.multiply(n).longValueExact(),
        k -> (Z.valueOf(k).isProbablePrime() && Z.TWO.multiply(n).subtract(k).isProbablePrime() && Z.TWO
        .multiply(n).subtract(k).mod(Z.FOUR).equals(Z.ONE)) ? Z.ONE : Z.ZERO));
  }
}
