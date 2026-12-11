package irvine.oeis.a209;

import irvine.oeis.LambdaSequence;

/**
 * A209529 Half the number of (n+1)X(n+1) 0..2 arrays with every 2X2 subblock having exactly two distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209529 extends LambdaSequence {

  /** Construct the sequence. */
  public A209529() {
    super(1, n -> A209534.count(n + 1, n + 1));
  }
}
