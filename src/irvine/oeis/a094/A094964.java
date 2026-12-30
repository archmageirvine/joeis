package irvine.oeis.a094;

import irvine.oeis.a000.A000796;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;

/**
 * A094964 A continued fraction transformation of Pi.
 * @author Gregory Morse
 */
public class A094964 extends DecimalExpansionFromContinuedFractionSequence {

  /** Construct the sequence. */
  public A094964() {
    super(1, new A000796());
  }
}
