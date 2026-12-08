package irvine.oeis.a213;

import irvine.oeis.BlockSumArray;
import irvine.oeis.LambdaSequence;

/**
 * A213692 Half the number of (n+1) X (n+1) symmetric 0..3 arrays with no 2 X 2 subblock summing to 6.
 * @author Gregory Morse
 */
public class A213692 extends LambdaSequence {

  /** Construct the sequence. */
  public A213692() {
    super(1, new BlockSumArray(1, 2, 2, 4, 2, 0, 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 12)::symmetricSquare);
  }
}
