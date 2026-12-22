package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A217129 Numbers n such that n^4 + 1 is not prime.
 * @author Gregory Morse
 */
public class A217129 extends FilterSequence {

  /** Construct the sequence. */
  public A217129() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !n.pow(4).add(1).isProbablePrime());
  }
}
