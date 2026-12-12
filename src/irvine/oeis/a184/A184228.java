package irvine.oeis.a184;

import irvine.oeis.BlockSumProfileArray;
import irvine.oeis.LambdaSequence;

/**
 * A184228 Half the number of (n+1)X7 0..3 arrays with every 2X2 subblock diagonal sum differing from its antidiagonal sum by more than 3.
 * @author Gregory Morse
 */
public class A184228 extends LambdaSequence {

  /** Construct the sequence. */
  public A184228() {
    this(new BlockSumProfileArray(3, 0, 1, 2));
  }

  private A184228(final BlockSumProfileArray blocks) {
    super(1, n -> blocks.matrixElement(n + 1, 7));
  }
}
