package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.OrderedBlockSizes;

/**
 * A270496 Sum of the sizes of the fourth blocks in all set partitions of {1,2,...,n}.
 * @author Gregory Morse
 */
public class A270496 extends LambdaSequence {

  /** Construct the sequence. */
  public A270496() {
    this(new OrderedBlockSizes());
  }

  private A270496(final OrderedBlockSizes sizes) {
    super(4, n -> sizes.get(Math.toIntExact(n), 4));
  }
}
