package irvine.oeis.a246;

import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.LambdaSequence;

/**
 * A246073 Number of permutations p on [2n] satisfying p^n(i) = i for all i in [n].
 * @author Gregory Morse
 */
public class A246073 extends LambdaSequence {

  /** Construct the sequence. */
  public A246073() {
    super(0, n -> EndofunctionPowerPairs.fixesSubset(Math.toIntExact(2 * n), Math.toIntExact(n),
            Math.toIntExact(n), true));
  }
}
