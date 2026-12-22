package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.OrderedBlockSizes;

/**
 * A270497 Sum of the sizes of the fifth blocks in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270497 extends LambdaSequence {

  /** Construct the sequence. */
  public A270497() {
    this(new OrderedBlockSizes());
  }

  private A270497(final OrderedBlockSizes sizes) {
    super(5, n -> sizes.get(Math.toIntExact(n), 5));
  }
}
