package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.OrderedBlockSizes;

/**
 * A270501 Sum of the sizes of the ninth blocks in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270501 extends LambdaSequence {

  /** Construct the sequence. */
  public A270501() {
    this(new OrderedBlockSizes());
  }

  private A270501(final OrderedBlockSizes sizes) {
    super(9, n -> sizes.get(Math.toIntExact(n), 9));
  }
}
