package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A126108 Numbers k such that k^2-2 and (k+2)^2-2 are primes.
 * @author Gregory Morse
 */
public class A126108 extends FilterSequence {

  /** Construct the sequence. */
  public A126108() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().subtract(2).isProbablePrime() && n.add(2).square().subtract(2).isProbablePrime());
  }
}
