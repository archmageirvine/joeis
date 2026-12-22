package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A364877 Numbers k such that 2*pi(k) + k is a prime number.
 * @author Gregory Morse
 */
public class A364877 extends FilterSequence {

  /** Construct the sequence. */
  public A364877() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME_PI.z(n).multiply(2).add(n).isProbablePrime());
  }
}
