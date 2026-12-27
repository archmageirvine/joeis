package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A154111 Numbers n such that (n+1)^2 - n^3 is a (positive or negative) prime.
 * @author Gregory Morse
 */
public class A154111 extends FilterSequence {

  /** Construct the sequence. */
  public A154111() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.add(1).square().subtract(n.pow(3)).abs().isProbablePrime());
  }
}
