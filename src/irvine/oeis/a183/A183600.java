package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A183600 1/6 the number of (n+1)X7 0..2 arrays with every 2X2 subblock containing all three values.
 * @author Gregory Morse
 */
public class A183600 extends LambdaSequence {

  /** Construct the sequence. */
  public A183600() {
    this(new BlockConstraintArray(1, 1, 1, 3, Rule.DISTINCT_VALUES, false, true, 3));
  }

  private A183600(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), 7).divide(6));
  }
}
