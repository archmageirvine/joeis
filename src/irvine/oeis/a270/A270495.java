package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.OrderedBlockSizes;

/**
 * A270495 Sum of the sizes of the third blocks in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270495 extends LambdaSequence {

  /** Construct the sequence. */
  public A270495() {
    this(new OrderedBlockSizes());
  }

  private A270495(final OrderedBlockSizes sizes) {
    super(3, n -> sizes.get(Math.toIntExact(n), 3));
  }
}
