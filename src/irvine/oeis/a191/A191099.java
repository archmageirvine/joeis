package irvine.oeis.a191;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a000.A000110;

/**
 * A191099 5th differences of Bell numbers.
 * @author Gregory Morse
 */
public class A191099 extends DifferenceSequence {

  /** Construct the sequence. */
  public A191099() {
    super(new DifferenceSequence(new DifferenceSequence(new DifferenceSequence(new DifferenceSequence(new A000110())))));
  }
}
