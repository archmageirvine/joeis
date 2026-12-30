package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079171 Number of isomorphism classes of closed binary operations (groupoids) on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079171 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079171() {
    super(1, 0, 0, Output.BY_SIZE);
  }
}
