package irvine.oeis.a234;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.LambdaSequence;

/**
 * A234258 Number of (n+1) X (n+1) 0..2 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 2 (constant-stress 1 X 1 tilings).
 * antidiagonal sum by 2 (constant-stress 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A234258 extends LambdaSequence {

  /** Construct the sequence. */
  public A234258() {
    super(1, new ConstantStressArray(2, 2, false)::square);
  }
}
