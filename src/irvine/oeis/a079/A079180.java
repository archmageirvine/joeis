package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079180 Number of isomorphism classes of anti-associative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079180 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079180() {
    super(0, ANTI_ASSOCIATIVE, 0, Output.CLASSES);
  }
}
