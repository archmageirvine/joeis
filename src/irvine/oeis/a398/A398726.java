package irvine.oeis.a398;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleCounter;

/**
 * A398726 Sum of the distinct cycle sizes over all permutations of [n].
 * @author Gregory Morse
 */
public class A398726 extends LambdaSequence {

  /** Construct the sequence. */
  public A398726() {
    super(0, n -> IntStream.rangeClosed(1, Math.toIntExact(n))
      .mapToObj(k -> Functions.FACTORIAL.z(n).subtract(PermutationCycleCounter.withoutLength(Math.toIntExact(n), k)).multiply(k))
      .reduce(Z.ZERO, Z::add));
  }
}
