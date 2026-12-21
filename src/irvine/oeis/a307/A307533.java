package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A307533 Primes p such that p+2 has exactly two distinct prime factors.
 * @author Gregory Morse
 */
public class A307533 extends FilterSequence {

  /** Construct the sequence. */
  public A307533() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.isProbablePrime() && Functions.OMEGA.z(n.add(2)).equals(Z.valueOf(2)));
  }
}
