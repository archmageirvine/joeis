package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332914 Number of entries in the tenth cycles of all permutations of [n] when cycles are ordered by increasing lengths.
 * @author Gregory Morse
 */
public class A332914 extends LambdaSequence {

  /** Construct the sequence. */
  public A332914() {
    super(10, new PermutationCycleRank(10, true)::total);
  }
}
