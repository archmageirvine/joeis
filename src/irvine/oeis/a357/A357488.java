package irvine.oeis.a357;

import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A357488 Number of integer partitions of 2n - 1 with the same length as alternating sum.
 * @author Gregory Morse
 */
public class A357488 extends LambdaSequence {
  /** Construct the sequence. */
  public A357488() {
    this(DirectSequence.create(new A357189()));
  }

  private A357488(final DirectSequence seq) {
    super(1, n -> seq.a(2 * n - 1));
  }
}
