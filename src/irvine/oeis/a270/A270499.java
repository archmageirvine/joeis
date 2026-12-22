package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.OrderedBlockSizes;

/**
 * A270499 Sum of the sizes of the seventh blocks in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270499 extends LambdaSequence {

  /** Construct the sequence. */
  public A270499() {
    this(new OrderedBlockSizes());
  }

  private A270499(final OrderedBlockSizes sizes) {
    super(7, n -> sizes.get(Math.toIntExact(n), 7));
  }
}
