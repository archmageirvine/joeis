package irvine.oeis.a183;

import irvine.oeis.LambdaSequence;

/**
 * A183766 1/32 the number of (2n+1) X 4 binary arrays with equal numbers of 2 X 2 subblocks with sum mod two being 0 and 1.
 * @author Gregory Morse
 */
public class A183766 extends LambdaSequence {

  /** Construct the sequence. */
  public A183766() {
    super(1, n -> A183772.count(2 * n + 1, 4));
  }
}
