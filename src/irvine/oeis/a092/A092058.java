package irvine.oeis.a092;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A092058 Numbers n such that 2*prime(n)^2 - 1 is prime.
 * @author Gregory Morse
 */
public class A092058 extends FilterSequence {

  /** Construct the sequence. */
  public A092058() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME.z(n).square().multiply(2).subtract(1).isProbablePrime());
  }
}
