package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A183773 Half the number of (n+1) X (n+1) binary arrays with no 2 X 2 subblock having exactly 2 ones.
 * @author Gregory Morse
 */
public class A183773 extends LambdaSequence {

  /** Construct the sequence. */
  public A183773() {
    this(new BlockConstraintArray(1, 1, 1, 2, Rule.SUM, false, true, 0, 1, 3, 4));
  }

  private A183773(final BlockConstraintArray blocks) {
    super(1, n -> blocks.matrixElement(Math.toIntExact(n + 1), Math.toIntExact(n + 1)).divide(2));
  }
}
