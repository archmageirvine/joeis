package irvine.oeis.a209;

import irvine.oeis.LambdaSequence;

/**
 * A209533 Half the number of (n+1)X8 0..2 arrays with every 2X2 subblock having exactly two distinct clockwise edge differences.
 * @author Georg Fischer
 */
public class A209533 extends LambdaSequence {

  /** Construct the sequence. */
  public A209533() {
    super(1, n -> A209534.count(n + 1, 8));
  }
}
