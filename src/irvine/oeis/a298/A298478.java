package irvine.oeis.a298;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RootedTreeDegreeCounts.Distinct;

/**
 * A298478 Number of unlabeled rooted trees with n nodes in which all positive outdegrees are different.
 * @author Gregory Morse
 */
public class A298478 extends LambdaSequence {

  /** Construct the sequence. */
  public A298478() {
    super(1, new Distinct()::count);
  }
}
