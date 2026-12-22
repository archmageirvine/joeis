package irvine.oeis.a245;

import irvine.oeis.DifferenceSequence;

/**
 * A245979 First differences of A245978.
 * @author Gregory Morse
 */
public class A245979 extends DifferenceSequence {

  /** Construct the sequence. */
  public A245979() {
    super(1, new A245978());
  }
}
