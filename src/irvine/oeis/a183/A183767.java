package irvine.oeis.a183;

import irvine.oeis.LambdaSequence;

/**
 * A183767 1/32 the number of (n+1) X 5 binary arrays with equal numbers of 2 X 2 subblocks with sum mod two being 0 and 1.
 * @author Georg Fischer
 */
public class A183767 extends LambdaSequence {

  /** Construct the sequence. */
  public A183767() {
    super(1, n -> A183772.count(n + 1, 5));
  }
}
