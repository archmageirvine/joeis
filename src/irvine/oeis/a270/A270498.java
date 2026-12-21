package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.OrderedBlockSizes;

/**
 * A270498 Sum of the sizes of the sixth blocks in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270498 extends LambdaSequence {

  /** Construct the sequence. */
  public A270498() {
    this(new OrderedBlockSizes());
  }

  private A270498(final OrderedBlockSizes sizes) {
    super(6, n -> sizes.get(Math.toIntExact(n), 6));
  }
}
