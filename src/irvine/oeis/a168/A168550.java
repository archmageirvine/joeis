package irvine.oeis.a168;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A168550 Natural numbers k for which 1 + 2*k^3 is prime.
 * @author Gregory Morse
 */
public class A168550 extends FilterSequence {

  /** Construct the sequence. */
  public A168550() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.pow(3).multiply(2).add(1).isProbablePrime());
  }
}
