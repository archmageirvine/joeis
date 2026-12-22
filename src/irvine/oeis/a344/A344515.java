package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A344515 Primes p such that 2^p-1 has exactly 3 distinct prime factors.
 * @author Gregory Morse
 */
public class A344515 extends FilterSequence {

  /** Construct the sequence. */
  public A344515() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && Functions.OMEGA.z(Z.valueOf(2).pow(n).subtract(1)).equals(Z.valueOf(3)));
  }
}
