package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleCounter;

/**
 * A329944 Number of permutations of [n] whose cycle lengths avoid primes.
 * @author Gregory Morse
 */
public class A329944 extends LambdaSequence {

  /** Construct the sequence. */
  public A329944() {
    this(new PermutationCycleCounter((k, j) -> !Z.valueOf(k).isProbablePrime() ? 0 : -1, false));
  }

  private A329944(final PermutationCycleCounter counter) {
    super(0, n -> counter.count(Math.toIntExact(n)));
  }
}
