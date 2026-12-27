package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A220789 Numbers n such that 2*prime(n)^2 - 1 is not prime.
 * @author Gregory Morse
 */
public class A220789 extends FilterSequence {

  /** Construct the sequence. */
  public A220789() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !Functions.PRIME.z(n).square().multiply(2).subtract(1).isProbablePrime());
  }
}
