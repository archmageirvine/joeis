package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332854 Number of entries in the fifth cycles of all permutations of [n] when cycles are ordered by decreasing lengths.
 * @author Gregory Morse
 */
public class A332854 extends LambdaSequence {

  /** Construct the sequence. */
  public A332854() {
    super(5, new PermutationCycleRank(5, false)::total);
  }
}
