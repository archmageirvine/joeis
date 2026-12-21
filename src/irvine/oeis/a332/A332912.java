package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332912 Number of entries in the eighth cycles of all permutations of [n] when cycles are ordered by increasing lengths.
 * @author Gregory Morse
 */
public class A332912 extends LambdaSequence {

  /** Construct the sequence. */
  public A332912() {
    super(8, new PermutationCycleRank(8, true)::total);
  }
}
