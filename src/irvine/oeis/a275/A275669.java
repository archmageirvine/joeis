package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A275669 Numbers k such that 3*k-1 is composite.
 * @author Gregory Morse
 */
public class A275669 extends FilterSequence {

  /** Construct the sequence. */
  public A275669() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !n.multiply(3).subtract(1).isProbablePrime());
  }
}
