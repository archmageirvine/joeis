package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079205 Number of isomorphism classes of non-associative non-commutative anti-associative anti-commutative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079205 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079205() {
    super(1, ANTI_ASSOCIATIVE | ANTI_COMMUTATIVE, ASSOCIATIVE | COMMUTATIVE, Output.BY_SIZE);
  }
}
