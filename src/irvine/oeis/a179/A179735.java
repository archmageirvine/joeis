package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179735 Number of permutations of 1..n with the sequence of sums of 8 adjacent elements having exactly 2 maxima.
 * @author Gregory Morse
 */
public class A179735 extends LambdaSequence {

  /** Construct the sequence. */
  public A179735() {
    super(9, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 8, 2));
  }
}
