package irvine.oeis.a379;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a377.A377091;

/**
 * A379061 First differences of A377091.
 * @author Gregory Morse
 */
public class A379061 extends DifferenceSequence {

  /** Construct the sequence. */
  public A379061() {
    super(0, new A377091());
  }
}
