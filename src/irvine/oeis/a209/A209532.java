package irvine.oeis.a209;

import irvine.oeis.LambdaSequence;

/**
 * A209532 Half the number of (n+1) X 7 0..2 arrays with every 2 X 2 subblock having exactly two distinct clockwise edge differences.
 * @author Georg Fischer
 */
public class A209532 extends LambdaSequence {

  /** Construct the sequence. */
  public A209532() {
    super(1, n -> A209534.count(n + 1, 7));
  }
}
