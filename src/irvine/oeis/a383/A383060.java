package irvine.oeis.a383;

import irvine.oeis.DifferenceSequence;

/**
 * A383060 First differences of A383059.
 * @author Gregory Morse
 */
public class A383060 extends DifferenceSequence {

  /** Construct the sequence. */
  public A383060() {
    super(1, new A383059());
  }
}
