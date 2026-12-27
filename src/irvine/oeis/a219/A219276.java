package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A219276 Numbers n such that T_4(n) is prime, where T_4(x) = 8x^4 - 8x^2 + 1 is the fourth Chebyshev polynomial (of the first kind).
 * @author Gregory Morse
 */
public class A219276 extends FilterSequence {

  /** Construct the sequence. */
  public A219276() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.pow(4).multiply(8).subtract(n.square().multiply(8)).add(1).isProbablePrime());
  }
}
