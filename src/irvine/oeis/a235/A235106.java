package irvine.oeis.a235;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.LambdaSequence;

/**
 * A235106 Number of (n+1) X (7+1) 0..6 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 4, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * antidiagonal sum by 4, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235106 extends LambdaSequence {

  /** Construct the sequence. */
  public A235106() {
    this(new ConstantStressArray(6, 4, true));
  }

  private A235106(final ConstantStressArray rule) {
    super(1, n -> rule.count(Math.toIntExact(n + 1), 8));
  }
}
