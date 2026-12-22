package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A173487 Integers n such that 4*prime(n)-+3 are nonconsecutive primes.
 * @author Gregory Morse
 */
public class A173487 extends FilterSequence {

  /** Construct the sequence. */
  public A173487() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).multiply(4).subtract(3).abs().isProbablePrime() && Functions.PRIME.z(n)
        .multiply(4).add(3).abs().isProbablePrime() && !Functions.NEXT_PRIME.z(Functions.PRIME.z(n)
        .multiply(4).subtract(3)).equals(Functions.PRIME.z(n).multiply(4).add(3)));
  }
}
