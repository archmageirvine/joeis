package irvine.oeis.a218;

import irvine.oeis.DifferenceSequence;

/**
 * A218774 First differences of A218772.
 * @author Gregory Morse
 */
public class A218774 extends DifferenceSequence {

  /** Construct the sequence. */
  public A218774() {
    super(1, new A218772());
  }
}
