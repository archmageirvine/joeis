package irvine.oeis.a213;

import irvine.oeis.BlockSumArray;
import irvine.oeis.LambdaSequence;

/**
 * A213694 Half the number of (n+1)X(n+1) symmetric 0..5 arrays with no 2X2 subblock summing to 10.
 * @author Gregory Morse
 */
public class A213694 extends LambdaSequence {

  /** Construct the sequence. */
  public A213694() {
    super(1, new BlockSumArray(1, 2, 2, 6, 2, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20)::symmetricSquare);
  }
}
