package irvine.oeis.a234;

import irvine.oeis.FixedTwoByTwoSum;
import irvine.oeis.LambdaSequence;

/**
 * A234737 Number of (n+1) X (7+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 8 (constant-stress 1 X 1 tilings).
 * antidiagonal sum by 8 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234737 extends LambdaSequence {

  /** Construct the sequence. */
  public A234737() {
    super(1, n -> FixedTwoByTwoSum.highStress(Math.toIntExact(n + 1), 8, 7, 8));
  }
}
