package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079244 Number of associative commutative non-anti-associative non-anti-commutative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079244 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079244() {
    super(1, ASSOCIATIVE | COMMUTATIVE, ANTI_ASSOCIATIVE | ANTI_COMMUTATIVE, Output.LABELED);
  }
}
