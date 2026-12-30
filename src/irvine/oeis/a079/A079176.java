package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079176 Number of non-anti-associative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079176 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079176() {
    super(1, 0, ANTI_ASSOCIATIVE, Output.LABELED);
  }
}
