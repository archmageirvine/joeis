package irvine.oeis.a079;

import irvine.oeis.BinaryOperationSequence;

/**
 * A079179 Number of anti-associative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079179 extends BinaryOperationSequence {

  /** Construct the sequence. */
  public A079179() {
    super(0, ANTI_ASSOCIATIVE, 0, Output.LABELED);
  }
}
