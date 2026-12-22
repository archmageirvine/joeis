package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A272902 Numbers k such that 6*k - 5 is not prime.
 * @author Gregory Morse
 */
public class A272902 extends FilterSequence {

  /** Construct the sequence. */
  public A272902() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !n.multiply(6).subtract(5).isProbablePrime());
  }
}
