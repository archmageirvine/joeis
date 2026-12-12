package irvine.oeis.a184;

import irvine.oeis.BlockSumProfileArray;
import irvine.oeis.LambdaSequence;

/**
 * A184227 Half the number of (n+1) X 6 0..3 arrays with every 2 X 2 subblock diagonal sum differing from its antidiagonal sum by more than 3.
 * @author Gregory Morse
 */
public class A184227 extends LambdaSequence {

  /** Construct the sequence. */
  public A184227() {
    this(new BlockSumProfileArray(3, 0, 1, 2));
  }

  private A184227(final BlockSumProfileArray blocks) {
    super(1, n -> blocks.matrixElement(n + 1, 6));
  }
}
