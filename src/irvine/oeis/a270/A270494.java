package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.OrderedBlockSizes;

/**
 * A270494 Sum of the sizes of the second blocks in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270494 extends LambdaSequence {

  /** Construct the sequence. */
  public A270494() {
    this(new OrderedBlockSizes());
  }

  private A270494(final OrderedBlockSizes sizes) {
    super(2, n -> sizes.get(Math.toIntExact(n), 2));
  }
}
