package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A093734 Primes p such that both prime(p) + prime(p+1) +/-1 are also primes.
 * @author Gregory Morse
 */
public class A093734 extends FilterSequence {

  /** Construct the sequence. */
  public A093734() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && Functions.PRIME.z(n).add(Functions.PRIME.z(n.add(1)))
        .subtract(1).isProbablePrime() && Functions.PRIME.z(n).add(Functions.PRIME.z(n.add(1)))
        .add(1).isProbablePrime());
  }
}
