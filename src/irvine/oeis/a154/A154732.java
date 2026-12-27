package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A154732 Integers k such that (k^3 + k^2) -+ 1 are primes.
 * @author Gregory Morse
 */
public class A154732 extends FilterSequence {

  /** Construct the sequence. */
  public A154732() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.pow(3).add(n.square()).subtract(1).isProbablePrime() && n.pow(3).add(n.square())
        .add(1).isProbablePrime());
  }
}
