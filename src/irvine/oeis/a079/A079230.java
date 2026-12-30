package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079230 Number of non-associative non-commutative non-anti-associative non-anti-commutative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079230 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079230() {
    super(1, 0, ASSOCIATIVE | ANTI_ASSOCIATIVE | COMMUTATIVE | ANTI_COMMUTATIVE, Output.LABELED);
  }
}
