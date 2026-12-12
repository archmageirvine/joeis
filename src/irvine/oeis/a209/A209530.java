package irvine.oeis.a209;

import irvine.oeis.LambdaSequence;

/**
 * A209530 Half the number of (n+1) X 3 0..2 arrays with every 2 X 2 subblock having exactly two distinct clockwise edge differences.
 * @author Georg Fischer
 */
public class A209530 extends LambdaSequence {

  /** Construct the sequence. */
  public A209530() {
    super(1, n -> A209534.count(n + 1, 3));
  }
}
