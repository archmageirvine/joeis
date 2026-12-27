package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A248785 Numbers k with the property that p = k^2 - 13 and q = k^2 + 13 are consecutive primes.
 * @author Gregory Morse
 */
public class A248785 extends FilterSequence {

  /** Construct the sequence. */
  public A248785() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().subtract(13).abs().isProbablePrime() && Functions.NEXT_PRIME.z(n.square()
        .subtract(13)).equals(n.square().add(13)));
  }
}
