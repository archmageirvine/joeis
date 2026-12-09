package irvine.oeis.a235;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.LambdaSequence;

/**
 * A235025 Number of (n+1) X (7+1) 0..5 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 3, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * antidiagonal sum by 3, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235025 extends LambdaSequence {

  /** Construct the sequence. */
  public A235025() {
    this(new ConstantStressArray(5, 3, true));
  }

  private A235025(final ConstantStressArray rule) {
    super(1, n -> rule.count(Math.toIntExact(n + 1), 8));
  }
}
