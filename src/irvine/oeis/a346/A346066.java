package irvine.oeis.a346;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleCounter;

/**
 * A346066 Sum of GCD of cycle lengths over all permutations of [n].
 * @author Gregory Morse
 */
public class A346066 extends LambdaSequence {

  /** Construct the sequence. */
  public A346066() {
    super(0, n -> IntStream.rangeClosed(1, Math.toIntExact(n))
      .filter(k -> n % k == 0)
      .mapToObj(k -> PermutationCycleCounter.multiples(Math.toIntExact(n), k, true).multiply(Functions.PHI.z(k)))
      .reduce(Z.ZERO, Z::add));
  }
}
