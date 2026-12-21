package irvine.oeis.a309;

import irvine.oeis.a000.A000578;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A309930 Decimal expansion of the constant whose continued fraction representation is the cubes [0; 1, 8, 27, 64, ...], A000578.
 * @author Gregory Morse
 */
public class A309930 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A309930() {
    super(0, new DecimalExpansionFromContinuedFractionSequence(0, new A000578().skip(1)).getCR().inverse());
  }
}
