package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179726 Number of permutations of 1..n with the sequence of sums of 5 adjacent elements having exactly 3 maxima.
 * @author Gregory Morse
 */
public class A179726 extends LambdaSequence {

  /** Construct the sequence. */
  public A179726() {
    super(8, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 5, 3));
  }
}
