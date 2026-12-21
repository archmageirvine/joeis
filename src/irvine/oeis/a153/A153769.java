package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A153769 Numbers n such that 8n-9 is not prime.
 * @author Gregory Morse
 */
public class A153769 extends FilterSequence {

  /** Construct the sequence. */
  public A153769() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> !n.multiply(8).subtract(9).isProbablePrime());
  }
}
