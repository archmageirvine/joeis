package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079209 Number of isomorphism classes of associative commutative non-anti-associative non-anti-commutative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079209 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079209() {
    super(1, ASSOCIATIVE | COMMUTATIVE, ANTI_ASSOCIATIVE | ANTI_COMMUTATIVE, Output.BY_SIZE);
  }
}
