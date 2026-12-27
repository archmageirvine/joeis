package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A113537 Numbers k such that k^2 + 11 and k^2 + 13 are primes.
 * @author Gregory Morse
 */
public class A113537 extends FilterSequence {

  /** Construct the sequence. */
  public A113537() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.square().add(11).isProbablePrime() && n.square().add(13).isProbablePrime());
  }
}
