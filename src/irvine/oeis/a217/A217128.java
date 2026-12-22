package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A217128 Numbers n such that (2n)^4 + 1 is not prime.
 * @author Gregory Morse
 */
public class A217128 extends FilterSequence {

  /** Construct the sequence. */
  public A217128() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !n.multiply(2).pow(4).add(1).isProbablePrime());
  }
}
