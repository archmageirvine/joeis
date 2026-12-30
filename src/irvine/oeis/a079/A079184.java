package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079184 Number of isomorphism classes of non-commutative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079184 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079184() {
    super(1, 0, COMMUTATIVE, Output.BY_SIZE);
  }
}
