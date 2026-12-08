package irvine.oeis.a213;

import irvine.oeis.BlockSumArray;
import irvine.oeis.LambdaSequence;

/**
 * A213695 Half the number of (n+1)X(n+1) symmetric 0..6 arrays with no 2X2 subblock summing to 12.
 * @author Gregory Morse
 */
public class A213695 extends LambdaSequence {

  /** Construct the sequence. */
  public A213695() {
    super(1, new BlockSumArray(1, 2, 2, 7, 2, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24)::symmetricSquare);
  }
}
