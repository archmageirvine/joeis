package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A109306 Numbers k such that k^2 + (k-1)^2 and k^2 + (k+1)^2 are both primes.
 * @author Gregory Morse
 */
public class A109306 extends FilterSequence {

  /** Construct the sequence. */
  public A109306() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      n.square().add(n.add(1).square()).isProbablePrime() && n.square().add(n.subtract(1)
        .square()).isProbablePrime());
  }
}
