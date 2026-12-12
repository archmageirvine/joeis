package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrderedThinningTrees;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A124344 Number of ordered rooted trees on n nodes with thinning limbs.
 * @author Gregory Morse
 */
public class A124344 extends AffineSubsequence {

  /** Construct the sequence. */
  public A124344() {
    super(1, new LambdaSequence(0, new OrderedThinningTrees()::total), 1, -1);
  }
}
