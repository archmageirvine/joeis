package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A249446 Numbers n such that 2*(n^2-1) - 1 and 2*(n^2-1) + 1 are primes.
 * @author Gregory Morse
 */
public class A249446 extends FilterSequence {

  /** Construct the sequence. */
  public A249446() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.square().multiply(2).subtract(3).isProbablePrime() && n.square().multiply(2)
        .subtract(1).isProbablePrime());
  }
}
