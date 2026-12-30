package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079235 Number of isomorphism classes of non-associative non-commutative anti-associative non-anti-commutative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079235 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079235() {
    super(1, ANTI_ASSOCIATIVE, ASSOCIATIVE | COMMUTATIVE | ANTI_COMMUTATIVE, Output.CLASSES);
  }
}
