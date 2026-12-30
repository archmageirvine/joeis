package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079194 Number of isomorphism classes of non-associative non-commutative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079194 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079194() {
    super(0, 0, ASSOCIATIVE | COMMUTATIVE, Output.BY_SIZE);
  }
}
