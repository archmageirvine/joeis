package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332856 Number of entries in the seventh cycles of all permutations of [n] when cycles are ordered by decreasing lengths.
 * @author Gregory Morse
 */
public class A332856 extends LambdaSequence {

  /** Construct the sequence. */
  public A332856() {
    super(7, new PermutationCycleRank(7, false)::total);
  }
}
