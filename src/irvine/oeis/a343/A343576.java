package irvine.oeis.a343;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleCounter;

/**
 * A343576 Number of permutations of [n] without fixed points and all cycles equal length.
 * @author Gregory Morse
 */
public class A343576 extends LambdaSequence {

  /** Construct the sequence. */
  public A343576() {
    super(0, n -> n == 0 ? Z.ONE : Arrays.stream(Jaguar.factor(n).divisors())
      .filter(k -> !Z.ONE.equals(k))
      .map(k -> PermutationCycleCounter.monoCycleCount(Math.toIntExact(n), k.intValueExact()))
      .reduce(Z.ZERO, Z::add));
  }
}
