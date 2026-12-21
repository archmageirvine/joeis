package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332908 Number of entries in the fourth cycles of all permutations of [n] when cycles are ordered by increasing lengths.
 * @author Gregory Morse
 */
public class A332908 extends LambdaSequence {

  /** Construct the sequence. */
  public A332908() {
    super(4, new PermutationCycleRank(4, true)::total);
  }
}
