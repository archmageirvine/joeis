package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A153196 Numbers k such that 6*k+5 and 6*k+7 are twin primes.
 * @author Gregory Morse
 */
public class A153196 extends FilterSequence {

  /** Construct the sequence. */
  public A153196() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> n.multiply(6).add(5).isProbablePrime() && n.multiply(6).add(7).isProbablePrime());
  }
}
