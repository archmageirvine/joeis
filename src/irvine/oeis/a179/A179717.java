package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179717 Number of permutations of 1..n with the sequence of sums of 3 adjacent elements having exactly 2 maxima.
 * @author Gregory Morse
 */
public class A179717 extends LambdaSequence {

  /** Construct the sequence. */
  public A179717() {
    super(4, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 3, 2));
  }
}
