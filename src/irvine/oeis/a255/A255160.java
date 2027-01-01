package irvine.oeis.a255;

import irvine.oeis.InverseSequence;
import irvine.oeis.a254.A254885;

/**
 * A255160 Least positive integer m with A254885(m) = n.
 * @author Gregory Morse
 */
public class A255160 extends InverseSequence {

  /** Construct the sequence. */
  public A255160() {
    super(1, new A254885());
  }
}
