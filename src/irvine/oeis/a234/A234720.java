package irvine.oeis.a234;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.LambdaSequence;

/**
 * A234720 Number of (n+1) X (n+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 7 (constant-stress 1 X 1 tilings).
 * antidiagonal sum by 7 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234720 extends LambdaSequence {

  /** Construct the sequence. */
  public A234720() {
    super(1, new ConstantStressArray(7, 7, false)::square);
  }
}
