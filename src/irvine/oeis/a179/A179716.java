package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179716 Number of permutations of 1..n with the sequence of sums of 3 adjacent elements having exactly 1 maximum.
 * @author Gregory Morse
 */
public class A179716 extends LambdaSequence {

  /** Construct the sequence. */
  public A179716() {
    super(2, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 3, 1));
  }
}
