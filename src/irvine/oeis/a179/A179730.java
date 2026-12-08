package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179730 Number of permutations of 1..n with the sequence of sums of 6 adjacent elements having exactly 3 maxima.
 * @author Gregory Morse
 */
public class A179730 extends LambdaSequence {

  /** Construct the sequence. */
  public A179730() {
    super(9, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 6, 3));
  }
}
