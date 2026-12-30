package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079204 Number of isomorphism classes of non-associative non-commutative anti-associative non-anti-commutative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079204 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079204() {
    super(1, ANTI_ASSOCIATIVE, ASSOCIATIVE | COMMUTATIVE | ANTI_COMMUTATIVE, Output.BY_SIZE);
  }
}
