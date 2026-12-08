package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179724 Number of permutations of 1..n with the sequence of sums of 5 adjacent elements having exactly 1 maximum.
 * @author Gregory Morse
 */
public class A179724 extends LambdaSequence {

  /** Construct the sequence. */
  public A179724() {
    super(4, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 5, 1));
  }
}
