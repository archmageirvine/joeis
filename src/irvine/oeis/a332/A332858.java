package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332858 Number of entries in the ninth cycles of all permutations of [n] when cycles are ordered by decreasing lengths.
 * @author Gregory Morse
 */
public class A332858 extends LambdaSequence {

  /** Construct the sequence. */
  public A332858() {
    super(9, new PermutationCycleRank(9, false)::total);
  }
}
