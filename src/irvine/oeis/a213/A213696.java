package irvine.oeis.a213;

import irvine.oeis.BlockSumArray;
import irvine.oeis.LambdaSequence;

/**
 * A213696 Half the number of (n+1)X(n+1) symmetric 0..7 arrays with no 2X2 subblock summing to 14.
 * @author Gregory Morse
 */
public class A213696 extends LambdaSequence {

  /** Construct the sequence. */
  public A213696() {
    super(1, new BlockSumArray(1, 2, 2, 8, 2, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28)::symmetricSquare);
  }
}
