package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079197 Number of isomorphism classes of non-associative commutative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079197 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079197() {
    super(1, COMMUTATIVE, ASSOCIATIVE, Output.BY_SIZE);
  }
}
