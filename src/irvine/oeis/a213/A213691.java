package irvine.oeis.a213;

import irvine.oeis.BlockSumArray;
import irvine.oeis.LambdaSequence;

/**
 * A213691 Half the number of (n+1)X(n+1) symmetric 0..2 arrays with no 2X2 subblock summing to 4.
 * @author Gregory Morse
 */
public class A213691 extends LambdaSequence {

  /** Construct the sequence. */
  public A213691() {
    super(1, new BlockSumArray(1, 2, 2, 3, 2, 0, 1, 2, 3, 5, 6, 7, 8)::symmetricSquare);
  }
}
