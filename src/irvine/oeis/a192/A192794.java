package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A192794 Numbers k such that k + 2 and k^2 + 4 are primes.
 * @author Gregory Morse
 */
public class A192794 extends FilterSequence {

  /** Construct the sequence. */
  public A192794() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> n.add(2).isProbablePrime() && n.square().add(4).isProbablePrime());
  }
}
