package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079232 Number of non-associative non-commutative non-anti-associative anti-commutative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079232 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079232() {
    super(1, ANTI_COMMUTATIVE, ASSOCIATIVE | ANTI_ASSOCIATIVE | COMMUTATIVE, Output.LABELED);
  }
}
