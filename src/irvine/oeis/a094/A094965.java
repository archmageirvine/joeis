package irvine.oeis.a094;

import irvine.oeis.a001.A001113;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;

/**
 * A094965 A continued fraction transformation of e.
 * @author Gregory Morse
 */
public class A094965 extends DecimalExpansionFromContinuedFractionSequence {

  /** Construct the sequence. */
  public A094965() {
    super(1, new A001113());
  }
}
