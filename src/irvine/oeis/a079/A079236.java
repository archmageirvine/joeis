package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079236 Number of non-associative non-commutative anti-associative anti-commutative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079236 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079236() {
    super(1, ANTI_ASSOCIATIVE | ANTI_COMMUTATIVE, ASSOCIATIVE | COMMUTATIVE, Output.LABELED);
  }
}
