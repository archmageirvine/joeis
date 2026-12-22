package irvine.oeis.a382;

import irvine.oeis.DifferenceSequence;

/**
 * A382622 First differences of A382621.
 * @author Gregory Morse
 */
public class A382622 extends DifferenceSequence {

  /** Construct the sequence. */
  public A382622() {
    super(1, new A382621());
  }
}
