package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079203 Number of isomorphism classes of non-associative non-commutative non-anti-associative anti-commutative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079203 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079203() {
    super(1, ANTI_COMMUTATIVE, ASSOCIATIVE | ANTI_ASSOCIATIVE | COMMUTATIVE, Output.BY_SIZE);
  }
}
