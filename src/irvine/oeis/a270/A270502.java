package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.OrderedBlockSizes;

/**
 * A270502 Sum of the sizes of the tenth blocks in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270502 extends LambdaSequence {

  /** Construct the sequence. */
  public A270502() {
    this(new OrderedBlockSizes());
  }

  private A270502(final OrderedBlockSizes sizes) {
    super(10, n -> sizes.get(Math.toIntExact(n), 10));
  }
}
