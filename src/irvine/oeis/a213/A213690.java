package irvine.oeis.a213;

import irvine.oeis.BlockSumArray;
import irvine.oeis.LambdaSequence;

/**
 * A213690 Half the number of (n+1)X(n+1) symmetric 0..1 arrays with no 2X2 subblock summing to 2.
 * @author Gregory Morse
 */
public class A213690 extends LambdaSequence {

  /** Construct the sequence. */
  public A213690() {
    super(1, new BlockSumArray(1, 2, 2, 2, 2, 0, 1, 3, 4)::symmetricSquare);
  }
}
