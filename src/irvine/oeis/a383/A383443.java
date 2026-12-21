package irvine.oeis.a383;

import irvine.oeis.DifferenceSequence;

/**
 * A383443 First differences of A383442.
 * @author Gregory Morse
 */
public class A383443 extends DifferenceSequence {

  /** Construct the sequence. */
  public A383443() {
    super(0, new A383442());
  }
}
