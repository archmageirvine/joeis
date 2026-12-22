package irvine.oeis.a245;

import irvine.oeis.DifferenceSequence;

/**
 * A245922 First differences of A245921.
 * @author Gregory Morse
 */
public class A245922 extends DifferenceSequence {

  /** Construct the sequence. */
  public A245922() {
    super(1, new A245921());
  }
}
