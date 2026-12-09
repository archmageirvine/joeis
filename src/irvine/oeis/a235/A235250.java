package irvine.oeis.a235;

import irvine.oeis.ConstantStressArray;
import irvine.oeis.LambdaSequence;

/**
 * A235250 Number of (n+1) X (n+1) 0..7 arrays with every 2 X 2 subblock having its diagonal sum differing from its antidiagonal sum by 7, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * antidiagonal sum by 7, with no adjacent elements equal (constant-stress tilted 1 X 1 tilings).
 * @author Gregory Morse
 */
public class A235250 extends LambdaSequence {

  /** Construct the sequence. */
  public A235250() {
    super(1, new ConstantStressArray(7, 7, true)::square);
  }
}
