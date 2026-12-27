package irvine.oeis.a323;

import irvine.oeis.FilterPositionSequence;

/**
 * A323304 Heinz numbers of integer partitions that cannot be arranged into a matrix with equal row-sums and equal column-sums.
 * @author Gregory Morse
 */
public class A323304 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A323304() {
    super(1, 1, new A323302(), k -> k.isZero());
  }
}
