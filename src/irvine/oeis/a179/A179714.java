package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179714 Number of permutations of 1..n with the sequence of sums of 2 adjacent elements having exactly 5 maxima.
 * @author Gregory Morse
 */
public class A179714 extends LambdaSequence {

  /** Construct the sequence. */
  public A179714() {
    super(9, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 2, 5));
  }
}
