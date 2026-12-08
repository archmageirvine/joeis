package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179715 Number of permutations of 1..n with the sequence of sums of 2 adjacent elements having exactly 6 maxima.
 * @author Gregory Morse
 */
public class A179715 extends LambdaSequence {

  /** Construct the sequence. */
  public A179715() {
    super(11, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 2, 6));
  }
}
