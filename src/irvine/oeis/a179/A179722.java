package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179722 Number of permutations of 1..n with the sequence of sums of 4 adjacent elements having exactly 3 maxima.
 * @author Gregory Morse
 */
public class A179722 extends LambdaSequence {

  /** Construct the sequence. */
  public A179722() {
    super(7, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 4, 3));
  }
}
