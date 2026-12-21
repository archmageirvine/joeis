package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332907 Number of entries in the third cycles of all permutations of [n] when cycles are ordered by increasing lengths.
 * @author Gregory Morse
 */
public class A332907 extends LambdaSequence {

  /** Construct the sequence. */
  public A332907() {
    super(3, new PermutationCycleRank(3, true)::total);
  }
}
