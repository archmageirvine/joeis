package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179725 Number of permutations of 1..n with the sequence of sums of 5 adjacent elements having exactly 2 maxima.
 * @author Gregory Morse
 */
public class A179725 extends LambdaSequence {

  /** Construct the sequence. */
  public A179725() {
    super(6, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 5, 2));
  }
}
