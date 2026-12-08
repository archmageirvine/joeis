package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179719 Number of permutations of 1..n with the sequence of sums of 3 adjacent elements having exactly 4 maxima.
 * @author Gregory Morse
 */
public class A179719 extends LambdaSequence {

  /** Construct the sequence. */
  public A179719() {
    super(8, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 3, 4));
  }
}
