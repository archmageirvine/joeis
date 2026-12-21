package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A237990 Numbers m such that the numbers of primes, even positive integers and odd positive integers less than or equal to m are all even.
 * @author Gregory Morse
 */
public class A237990 extends FilterSequence {

  /** Construct the sequence. */
  public A237990() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(4).add(4)), n -> Functions.PRIME_PI.z(n).isEven());
  }
}
