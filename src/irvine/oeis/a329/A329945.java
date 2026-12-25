package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleCounter;

/**
 * A329945 Number of permutations of [n] whose cycle lengths avoid squares.
 * @author Gregory Morse
 */
public class A329945 extends LambdaSequence {

  /** Construct the sequence. */
  public A329945() {
    this(new PermutationCycleCounter((k, j) -> !Z.valueOf(k).isSquare() ? 0 : -1, false));
  }

  private A329945(final PermutationCycleCounter counter) {
    super(0, n -> counter.count(Math.toIntExact(n)));
  }
}
