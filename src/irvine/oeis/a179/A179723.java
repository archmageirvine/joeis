package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179723 Number of permutations of 1..n with the sequence of sums of 4 adjacent elements having exactly 4 maxima.
 * @author Gregory Morse
 */
public class A179723 extends LambdaSequence {

  /** Construct the sequence. */
  public A179723() {
    super(9, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 4, 4));
  }
}
