package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A339022 a(n) is the floor of the average distance among first n primes.
 * @author Gregory Morse
 */
public class A339022 extends LambdaSequence {

  /** Construct the sequence. */
  public A339022() {
    super(2, n ->
      new Q(2, Z.valueOf(n).subtract(1).multiply(n)).multiply(Integers.SINGLETON.sum(2, n,
        j -> Integers.SINGLETON.sum(1, Z.valueOf(j).subtract(1).longValueExact(),
        i -> Functions.PRIME.z(j).subtract(Functions.PRIME.z(i))))).floor());
  }
}
