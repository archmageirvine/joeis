package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179728 Number of permutations of 1..n with the sequence of sums of 6 adjacent elements having exactly 1 maximum.
 * @author Gregory Morse
 */
public class A179728 extends LambdaSequence {

  /** Construct the sequence. */
  public A179728() {
    super(5, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 6, 1));
  }
}
