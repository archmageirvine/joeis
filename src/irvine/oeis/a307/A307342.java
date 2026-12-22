package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A307342 Products of four primes, except fourth powers of primes.
 * @author Gregory Morse
 */
public class A307342 extends FilterSequence {

  /** Construct the sequence. */
  public A307342() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(4)) && (Functions.OMEGA.z(n).compareTo(Z.valueOf(1)) > 0));
  }
}
