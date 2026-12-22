package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A342070 Numbers k such that there are more primes in the interval [2*k+1, 3*k] than there are in the interval [k+1, 2*k].
 * @author Gregory Morse
 */
public class A342070 extends FilterSequence {

  /** Construct the sequence. */
  public A342070() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Functions.PRIME_PI.z(n.multiply(3)).compareTo(Functions.PRIME_PI.z(n.multiply(2)).multiply(2)
        .subtract(Functions.PRIME_PI.z(n))) > 0);
  }
}
