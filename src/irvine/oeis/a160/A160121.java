package irvine.oeis.a160;

import irvine.oeis.DifferenceSequence;

/**
 * A160121 First differences of A160120.
 * @author Gregory Morse
 */
public class A160121 extends DifferenceSequence {

  /** Construct the sequence. */
  public A160121() {
    super(1, new A160120());
  }
}
