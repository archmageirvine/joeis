package irvine.oeis.a235;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.LambdaSequence;

/**
 * A235174 Number of (n+1) X (6+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 4, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * antidiagonal sum by 4, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235174 extends LambdaSequence {

  /** Construct the sequence. */
  public A235174() {
    this(new ConstantStressArray(7, 4, true));
  }

  private A235174(final ConstantStressArray rule) {
    super(1, n -> rule.count(Math.toIntExact(n + 1), 7));
  }
}
