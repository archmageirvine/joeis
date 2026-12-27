package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A173553 Numbers n such that 5+38*n^2 is not a prime.
 * @author Gregory Morse
 */
public class A173553 extends FilterSequence {

  /** Construct the sequence. */
  public A173553() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !n.square().multiply(38).add(5).isProbablePrime());
  }
}
