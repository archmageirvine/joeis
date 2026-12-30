package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079185 Number of isomorphism classes of commutative closed binary operations (groupoids) on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079185 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079185() {
    super(1, COMMUTATIVE, 0, Output.BY_SIZE);
  }
}
