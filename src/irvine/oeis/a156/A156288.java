package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A156288 Numbers n such that 4*n-5 is not a prime number.
 * @author Gregory Morse
 */
public class A156288 extends FilterSequence {

  /** Construct the sequence. */
  public A156288() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> !n.multiply(4).subtract(5).isProbablePrime());
  }
}
