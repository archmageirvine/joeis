package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A228358 Numbers k such that 3*k - 4 is not prime.
 * @author Gregory Morse
 */
public class A228358 extends FilterSequence {

  /** Construct the sequence. */
  public A228358() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !n.multiply(3).subtract(4).isProbablePrime());
  }
}
