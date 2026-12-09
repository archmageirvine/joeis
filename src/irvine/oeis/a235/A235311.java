package irvine.oeis.a235;

import irvine.oeis.FixedTwoByTwoSum;
import irvine.oeis.LambdaSequence;

/**
 * A235311 Number of (n+1) X (n+1) 0..6 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 7 (constant-stress 1 X 1 tilings).
 * antidiagonal sum by 7 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235311 extends LambdaSequence {

  /** Construct the sequence. */
  public A235311() {
    super(1, n -> FixedTwoByTwoSum.highStress(Math.toIntExact(n + 1), Math.toIntExact(n + 1), 6, 7));
  }
}
