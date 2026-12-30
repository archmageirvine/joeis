package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079234 Number of non-associative non-commutative anti-associative non-anti-commutative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079234 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079234() {
    super(1, ANTI_ASSOCIATIVE, ASSOCIATIVE | COMMUTATIVE | ANTI_COMMUTATIVE, Output.LABELED);
  }
}
