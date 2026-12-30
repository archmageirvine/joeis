package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079188 Number of isomorphism classes of non-anti-commutative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079188 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079188() {
    super(1, 0, ANTI_COMMUTATIVE, Output.BY_SIZE);
  }
}
