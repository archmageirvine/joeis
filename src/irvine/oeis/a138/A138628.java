package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A138628 Positive integers k such that 17*k-7 is prime.
 * @author Gregory Morse
 */
public class A138628 extends FilterSequence {

  /** Construct the sequence. */
  public A138628() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(17).subtract(7).isProbablePrime());
  }
}
