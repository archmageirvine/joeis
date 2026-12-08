package irvine.oeis.a213;

import irvine.oeis.BlockSumArray;
import irvine.oeis.LambdaSequence;

/**
 * A213693 Half the number of (n+1) X (n+1) symmetric 0..4 arrays with no 2 X 2 subblock summing to 8.
 * @author Gregory Morse
 */
public class A213693 extends LambdaSequence {

  /** Construct the sequence. */
  public A213693() {
    super(1, new BlockSumArray(1, 2, 2, 5, 2, 0, 1, 2, 3, 4, 5, 6, 7, 9, 10, 11, 12, 13, 14, 15, 16)::symmetricSquare);
  }
}
