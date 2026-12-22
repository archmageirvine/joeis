package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A237989 Numbers m such that the numbers of primes, even positive integers and odd positive integers less than or equal to m are all odd.
 * @author Gregory Morse
 */
public class A237989 extends FilterSequence {

  /** Construct the sequence. */
  public A237989() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(4).add(2)), n -> Functions.PRIME_PI.z(n).isOdd());
  }
}
