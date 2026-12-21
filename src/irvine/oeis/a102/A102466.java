package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A102466 Numbers such that the number of divisors is the sum of numbers of prime factors with and without repetitions.
 * @author Gregory Morse
 */
public class A102466 extends FilterSequence {

  /** Construct the sequence. */
  public A102466() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, n).equals(Functions.BIG_OMEGA.z(n).add(Functions.OMEGA.z(n))));
  }
}
