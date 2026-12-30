package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079174 Number of isomorphism classes of non-associative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079174 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079174() {
    super(1, 0, ASSOCIATIVE, Output.BY_SIZE);
  }
}
