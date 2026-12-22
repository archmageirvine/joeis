package irvine.oeis.a270;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.OrderedBlockSizes;

/**
 * A270529 Sum of the sizes of the (n+1)-th blocks in all set partitions of {1,2,...,2n+1}.
 * @author Gregory Morse
 */
public class A270529 extends LambdaSequence {

  /** Construct the sequence. */
  public A270529() {
    this(new OrderedBlockSizes());
  }

  private A270529(final OrderedBlockSizes sizes) {
    super(0, n -> sizes.get(Math.toIntExact(2 * n + 1), Math.toIntExact(n + 1)));
  }
}
