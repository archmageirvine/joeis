package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079181 Number of isomorphism classes of anti-associative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079181 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079181() {
    super(0, ANTI_ASSOCIATIVE, 0, Output.BY_SIZE);
  }
}
