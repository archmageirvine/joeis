package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079191 Number of isomorphism classes of anti-commutative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079191 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079191() {
    super(1, ANTI_COMMUTATIVE, 0, Output.BY_SIZE);
  }
}
