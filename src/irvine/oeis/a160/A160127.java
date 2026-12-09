package irvine.oeis.a160;

import irvine.oeis.DifferenceSequence;

/**
 * A160127 First differences of A160126.
 * @author Gregory Morse
 */
public class A160127 extends DifferenceSequence {

  /** Construct the sequence. */
  public A160127() {
    super(1, new A160126());
  }
}
