package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A089063 Numbers k such that 840*k + 175177943 is a prime.
 * @author Gregory Morse
 */
public class A089063 extends FilterSequence {

  /** Construct the sequence. */
  public A089063() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(840).add(175177943).isProbablePrime());
  }
}
