package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A319908 Lesser of twin primes pair p, such that the Mersenne numbers 2^p - 1 and 2^(p+2) - 1 have the same number of prime factors.
 * @author Gregory Morse
 */
public class A319908 extends FilterSequence {

  /** Construct the sequence. */
  public A319908() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && n.add(2).isProbablePrime() && Functions.BIG_OMEGA.z(Z.valueOf(2).pow(n)
        .subtract(1)).equals(Functions.BIG_OMEGA.z(Z.valueOf(2).pow(n.add(2)).subtract(1))));
  }
}
