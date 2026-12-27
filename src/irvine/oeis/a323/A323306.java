package irvine.oeis.a323;

import irvine.oeis.FilterPositionSequence;

/**
 * A323306 Heinz numbers of integer partitions that can be arranged into a matrix with equal row-sums and equal column-sums.
 * @author Gregory Morse
 */
public class A323306 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A323306() {
    super(1, 1, new A323302(), k -> !k.isZero());
  }
}
