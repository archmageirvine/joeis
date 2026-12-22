package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.OrderedBlockSizes;

/**
 * A270500 Sum of the sizes of the eighth blocks in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270500 extends LambdaSequence {

  /** Construct the sequence. */
  public A270500() {
    this(new OrderedBlockSizes());
  }

  private A270500(final OrderedBlockSizes sizes) {
    super(8, n -> sizes.get(Math.toIntExact(n), 8));
  }
}
